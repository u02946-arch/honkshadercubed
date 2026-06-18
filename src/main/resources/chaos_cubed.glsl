// chaos_cubed.glsl

// Core world-space cube quantization utilities for Chaos Cubed.

vec3 cubePos(vec3 p)
{
    return floor(p / 16.0) * 16.0 + 8.0;
}

float quantFogDistance(float d)
{
    return floor(d / 16.0) * 16.0;
}

float toonBands(float v, float bands)
{
    return floor(v * bands) / bands;
}

vec3 toonShade(vec3 color, float nDotL, float bands) {
    float q = toonBands(nDotL, bands);
    vec3 satBoost = vec3(1.05, 1.05, 1.02);
    return clamp(color * (q * 1.2) * satBoost, 0.0, 1.0);
}

float shadowSampleQuantized(sampler2D shadowMap, vec3 worldPos, mat4 lightMatrix)
{
    vec3 quantPos = cubePos(worldPos);
    vec4 lightSpace = lightMatrix * vec4(quantPos, 1.0);
    vec3 proj = lightSpace.xyz / lightSpace.w;
    vec2 uv = proj.xy * 0.5 + 0.5;
    float depth = proj.z * 0.5 + 0.5;
    return texture(shadowMap, uv).r < depth ? 0.0 : 1.0;
}

float waterWaveAt(vec3 worldPos, float time)
{
    vec3 cpos = cubePos(worldPos);
    float seed = fract(sin(dot(cpos.xy ,vec2(12.9898,78.233))) * 43758.5453);
    float wave = sin(time * 0.8 + seed * 6.283185) * 0.2;
    return wave;
}

float gridOverlay(vec3 worldPos, float thickness)
{
    vec3 p = worldPos;
    vec3 g = abs(mod(p, 16.0) - 8.0);
    float d = min(min(g.x, g.y), g.z);
    return step(d, thickness);
}
