package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class VN extends GR {
    public static String[] A01 = {"JXADnguvwbjBsYgslHoSHgr2xxMnawNn", "", "jNEAQ3UZ70aM1hHDYV2CS20ieNSkmYbb", "bnkACY5tQbsoiCdyBJgaOjSRI0w0kmrQ", "gVGuKveDeddXJzh5PaouiQlIwgfOoZnh", "qzMEUGGJ0FpDLYRljtzJ24rj8XT6rBKz", "LijUR", "ZVB7ZDT4TSe2rtQPBLBW6RwhtV59NTLq"};
    public GM A00;

    public abstract Pair<C02279t[], GO[]> A0V(GM gm, int[][][] r2, int[] r3) throws C9K;

    public static int A0Q(InterfaceC02269s[] interfaceC02269sArr, TrackGroup trackGroup) throws C9K {
        int formatSupportLevel = interfaceC02269sArr.length;
        int trackIndex = 0;
        for (int r3 = 0; r3 < bestRendererIndex; r3++) {
            InterfaceC02269s interfaceC02269s = interfaceC02269sArr[r3];
            for (int bestFormatSupportLevel = 0; bestFormatSupportLevel < bestRendererIndex; bestFormatSupportLevel++) {
                int bestRendererIndex = interfaceC02269s.AFt(trackGroup.A01(bestFormatSupportLevel));
                int bestRendererIndex2 = bestRendererIndex & 7;
                if (bestRendererIndex2 > trackIndex) {
                    formatSupportLevel = r3;
                    trackIndex = bestRendererIndex2;
                    if (trackIndex == 4) {
                        return formatSupportLevel;
                    }
                }
            }
        }
        return formatSupportLevel;
    }

    public static int[] A0R(InterfaceC02269s interfaceC02269s, TrackGroup trackGroup) throws C9K {
        int[] r2 = new int[trackGroup.A01];
        for (int i = 0; i < trackGroup.A01; i++) {
            r2[i] = interfaceC02269s.AFt(trackGroup.A01(i));
        }
        return r2;
    }

    public static int[] A0S(InterfaceC02269s[] interfaceC02269sArr) throws C9K {
        int[] r2 = new int[interfaceC02269sArr.length];
        for (int i = 0; i < r2.length; i++) {
            r2[i] = interfaceC02269sArr[i].AFv();
        }
        return r2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    @Override // com.facebook.ads.redexgen.X.GR
    public final GS A0T(InterfaceC02269s[] interfaceC02269sArr, TrackGroupArray trackGroupArray) throws C9K {
        InterfaceC02269s interfaceC02269s;
        int[] r3;
        int[] r4 = new int[interfaceC02269sArr.length + 1];
        TrackGroup[][] trackGroupArr = new TrackGroup[interfaceC02269sArr.length + 1][];
        int[][][] r10 = new int[interfaceC02269sArr.length + 1][][];
        for (int i = 0; i < trackGroupArr.length; i++) {
            trackGroupArr[i] = new TrackGroup[trackGroupArray.A01];
            r10[i] = new int[trackGroupArray.A01][];
            if (A01[2].charAt(17) != 'V') {
                throw new RuntimeException();
            }
            A01[1] = "";
        }
        int[] r9 = A0S(interfaceC02269sArr);
        for (int r8 = 0; r8 < trackGroupArray.A01; r8++) {
            TrackGroup trackGroupA01 = trackGroupArray.A01(r8);
            int r6 = A0Q(interfaceC02269sArr, trackGroupA01);
            int groupIndex = interfaceC02269sArr.length;
            if (A01[4].charAt(3) != 'u') {
                A01[6] = "flHuZy9qfiSfYNp536tqdaojA4";
                if (r6 == groupIndex) {
                    r3 = new int[trackGroupA01.A01];
                } else {
                    interfaceC02269s = interfaceC02269sArr[r6];
                    if (A01[4].charAt(3) != 'u') {
                        r3 = A0R(interfaceC02269s, trackGroupA01);
                    } else {
                        A01[1] = "";
                        r3 = A0R(interfaceC02269s, trackGroupA01);
                    }
                }
            } else {
                String[] strArr = A01;
                strArr[7] = "D4rc1OneeydPNAn3BWDV4yQ6n9XdhHzA";
                strArr[3] = "1lNTPVAxZlA71NpHB66K3LVNnVnwQcNq";
                if (r6 == groupIndex) {
                    r3 = new int[trackGroupA01.A01];
                } else {
                    interfaceC02269s = interfaceC02269sArr[r6];
                    if (A01[4].charAt(3) != 'u') {
                        r3 = A0R(interfaceC02269s, trackGroupA01);
                    } else {
                        A01[1] = "";
                        r3 = A0R(interfaceC02269s, trackGroupA01);
                    }
                }
            }
            int r1 = r4[r6];
            trackGroupArr[r6][r1] = trackGroupA01;
            r10[r6][r1] = r3;
            r4[r6] = r4[r6] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[interfaceC02269sArr.length];
        int[] r7 = new int[interfaceC02269sArr.length];
        for (int i2 = 0; i2 < interfaceC02269sArr.length; i2++) {
            int r5 = r4[i2];
            trackGroupArrayArr[i2] = new TrackGroupArray((TrackGroup[]) C0409Hx.A0k(trackGroupArr[i2], r5));
            r10[i2] = (int[][]) C0409Hx.A0k(r10[i2], r5);
            r7[i2] = interfaceC02269sArr[i2].A83();
        }
        GM gm = new GM(r7, trackGroupArrayArr, r9, r10, new TrackGroupArray((TrackGroup[]) C0409Hx.A0k(trackGroupArr[interfaceC02269sArr.length], r4[interfaceC02269sArr.length])));
        Pair<C02279t[], GO[]> pairA0V = A0V(gm, r10, r9);
        return new GS((C02279t[]) pairA0V.first, (GO[]) pairA0V.second, gm);
    }

    @Override // com.facebook.ads.redexgen.X.GR
    public final void A0U(Object obj) {
        this.A00 = (GM) obj;
    }
}
