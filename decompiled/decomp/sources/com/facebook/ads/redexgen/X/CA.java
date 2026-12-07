package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CA {
    public static C9 A00(int r18, long[] jArr, int[] r20, long j) {
        int chunkSamplesRemaining = 8192 / r18;
        int r3 = 0;
        for (int r0 : r20) {
            r3 += C0409Hx.A04(r0, chunkSamplesRemaining);
        }
        long[] jArr2 = new long[r3];
        int[] r12 = new int[r3];
        int originalSampleIndex = 0;
        long[] timestamps = new long[r3];
        int[] flags = new int[r3];
        int r4 = 0;
        int bufferSampleCount = 0;
        for (int r5 = 0; r5 < r20.length; r5++) {
            int rechunkedSampleCount = r20[r5];
            long j2 = jArr[r5];
            while (rechunkedSampleCount > 0) {
                int r7 = Math.min(chunkSamplesRemaining, rechunkedSampleCount);
                jArr2[bufferSampleCount] = j2;
                r12[bufferSampleCount] = r18 * r7;
                originalSampleIndex = Math.max(originalSampleIndex, r12[bufferSampleCount]);
                timestamps[bufferSampleCount] = ((long) r4) * j;
                flags[bufferSampleCount] = 1;
                j2 += (long) r12[bufferSampleCount];
                r4 += r7;
                rechunkedSampleCount -= r7;
                bufferSampleCount++;
            }
        }
        return new C9(jArr2, r12, originalSampleIndex, timestamps, flags, j * ((long) r4));
    }
}
