package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VQ implements FW {
    public static byte[] A04;
    public final int A00;
    public final List<VR> A01;
    public final long[] A02;
    public final long[] A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{19};
    }

    public VQ(List<VR> list) {
        this.A01 = list;
        int size = list.size();
        this.A00 = size;
        this.A02 = new long[size * 2];
        for (int r6 = 0; r6 < cueIndex; r6++) {
            VR vr = list.get(r6);
            int r4 = r6 * 2;
            this.A02[r4] = vr.A01;
            int arrayIndex = r4 + 1;
            this.A02[arrayIndex] = vr.A00;
        }
        long[] jArr = this.A02;
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        this.A03 = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final List<FV> A6T(long j) {
        ArrayList arrayList = null;
        VR vr = null;
        SpannableStringBuilder normalCueTextBuilder = null;
        for (int r4 = 0; r4 < this.A00; r4++) {
            long[] jArr = this.A02;
            if (jArr[r4 * 2] <= j && j < jArr[(r4 * 2) + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                VR vr2 = this.A01.get(r4);
                if (vr2.A00()) {
                    if (vr == null) {
                        vr = vr2;
                    } else {
                        String strA00 = A00(0, 1, 53);
                        if (normalCueTextBuilder == null) {
                            normalCueTextBuilder = new SpannableStringBuilder();
                            normalCueTextBuilder.append(vr.A0C).append((CharSequence) strA00).append(vr2.A0C);
                        } else {
                            normalCueTextBuilder.append((CharSequence) strA00).append(vr2.A0C);
                        }
                    }
                } else {
                    arrayList.add(vr2);
                }
            }
        }
        if (normalCueTextBuilder != null) {
            arrayList.add(new VR(normalCueTextBuilder));
        } else if (vr != null) {
            arrayList.add(vr);
        }
        if (arrayList != null) {
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final long A6t(int r3) {
        boolean z = true;
        HI.A03(r3 >= 0);
        if (r3 >= this.A03.length) {
            z = false;
        }
        HI.A03(z);
        return this.A03[r3];
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A6u() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.X.FW
    public final int A7L(long j) {
        int r1 = C0409Hx.A0A(this.A03, j, false, false);
        int index = this.A03.length;
        if (r1 < index) {
            return r1;
        }
        return -1;
    }
}
