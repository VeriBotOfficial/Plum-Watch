package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XO implements AJ {
    public boolean A04;
    public boolean A05;
    public int[] A06;
    public int[] A07;
    public ByteBuffer A02 = AJ.A00;
    public ByteBuffer A03 = AJ.A00;
    public int A00 = -1;
    public int A01 = -1;

    public final void A00(int[] r1) {
        this.A07 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A4N(int r6, int r7, int r8) throws AI {
        boolean z = !Arrays.equals(this.A07, this.A06);
        int[] r2 = this.A07;
        this.A06 = r2;
        if (r2 == null) {
            this.A04 = false;
            return z;
        }
        if (r8 == 2) {
            if (!z && this.A01 == r6 && this.A00 == r7) {
                return false;
            }
            this.A01 = r6;
            this.A00 = r7;
            boolean outputChannelsChanged = r7 != r2.length;
            this.A04 = outputChannelsChanged;
            int i = 0;
            while (true) {
                int[] r1 = this.A06;
                if (i >= r1.length) {
                    return true;
                }
                int r0 = r1[i];
                if (r0 < r7) {
                    boolean z2 = this.A04;
                    boolean outputChannelsChanged2 = r0 != i;
                    this.A04 = z2 | outputChannelsChanged2;
                    i++;
                } else {
                    throw new AI(r6, r7, r8);
                }
            }
        } else {
            throw new AI(r6, r7, r8);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final ByteBuffer A7O() {
        ByteBuffer byteBuffer = this.A03;
        ByteBuffer outputBuffer = AJ.A00;
        this.A03 = outputBuffer;
        return byteBuffer;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7P() {
        int[] r0 = this.A06;
        return r0 == null ? this.A00 : r0.length;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7Q() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final int A7R() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A8l() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final boolean A8q() {
        return this.A05 && this.A03 == AJ.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void AE6() {
        this.A05 = true;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void AE7(ByteBuffer byteBuffer) {
        HI.A04(this.A06 != null);
        int r6 = byteBuffer.position();
        int r5 = byteBuffer.limit();
        int position = this.A00;
        int r1 = (r5 - r6) / (position * 2);
        int position2 = this.A06.length;
        int r2 = position2 * r1 * 2;
        int position3 = this.A02.capacity();
        if (position3 < r2) {
            this.A02 = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());
        } else {
            this.A02.clear();
        }
        while (r6 < r5) {
            for (int position4 : this.A06) {
                this.A02.putShort(byteBuffer.getShort((position4 * 2) + r6));
            }
            int position5 = this.A00;
            r6 += position5 * 2;
        }
        byteBuffer.position(r5);
        this.A02.flip();
        this.A03 = this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void flush() {
        this.A03 = AJ.A00;
        this.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.AJ
    public final void reset() {
        flush();
        this.A02 = AJ.A00;
        this.A00 = -1;
        this.A01 = -1;
        this.A06 = null;
        this.A07 = null;
        this.A04 = false;
    }
}
