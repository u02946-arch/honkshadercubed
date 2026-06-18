package com.u02946arch.chaoscubed;

/**
 * Cloud voxel generator scaffold. Produces a 16x16x16 occupancy grid. In a real implementation this
 * would upload data into a GPU 3D texture or slice atlas and support streaming/LOD.
 */
public class CloudVoxelGenerator {

    public static final int SIZE = 16;

    /**
     * Generate a simple spherical-ish cloud blob in the 16^3 grid.
     */
    public static boolean[][][] generateBasicCloud() {
        boolean[][][] voxels = new boolean[SIZE][SIZE][SIZE];
        double cx = (SIZE-1)/2.0;
        double cy = (SIZE-1)/2.0;
        double cz = (SIZE-1)/2.0;
        double r = SIZE*0.45;
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                for (int z = 0; z < SIZE; z++) {
                    double dx = x - cx;
                    double dy = y - cy;
                    double dz = z - cz;
                    double d2 = dx*dx + dy*dy + dz*dz;
                    voxels[x][y][z] = d2 <= r*r;
                }
            }
        }
        return voxels;
    }
}
