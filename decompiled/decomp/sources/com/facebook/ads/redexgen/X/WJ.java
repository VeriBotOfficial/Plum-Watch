package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WJ implements InterfaceC0278Cg {
    public static byte[] A0D;
    public static final double[] A0E;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC0267Bm A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final boolean[] A0C = new boolean[4];
    public final Ch A0B = new Ch(128);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Format, Long> A00(Ch ch, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(ch.A02, ch.A00);
        int r4 = bArrCopyOf[4] & 255;
        int r3 = bArrCopyOf[5] & 255;
        int r14 = (r4 << 4) | (r3 >> 4);
        int r15 = ((r3 & 15) << 8) | (bArrCopyOf[6] & 255);
        float f = 1.0f;
        switch ((bArrCopyOf[7] & 240) >> 4) {
            case 2:
                f = (r15 * 4) / (r14 * 3);
                break;
            case 3:
                f = (r15 * 16) / (r14 * 9);
                break;
            case 4:
                f = (r15 * 121) / (r14 * 100);
                break;
        }
        Format formatA03 = Format.A03(str, A01(0, 11, 121), null, -1, -1, r14, r15, -1.0f, Collections.singletonList(bArrCopyOf), -1, f, null);
        long j = 0;
        int r6 = (bArrCopyOf[7] & 15) - 1;
        if (r6 >= 0) {
            double[] dArr = A0E;
            if (r6 < dArr.length) {
                double d = dArr[r6];
                int r2 = ch.A01;
                int r1 = (bArrCopyOf[r2 + 9] & 96) >> 5;
                int r5 = bArrCopyOf[r2 + 9] & 31;
                if (r1 != r5) {
                    d *= (((double) r1) + 1.0d) / ((double) (r5 + 1));
                }
                j = (long) (1000000.0d / d);
            }
        }
        return Pair.create(formatA03, Long.valueOf(j));
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0D = new byte[]{7, 24, 21, 20, 30, 94, 28, 1, 20, 22, 67};
    }

    static {
        A02();
        A0E = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4O(C0394Hh c0394Hh) {
        int r9 = c0394Hh.A06();
        int r6 = c0394Hh.A07();
        byte[] bArr = c0394Hh.A00;
        this.A04 += (long) c0394Hh.A04();
        this.A05.AEr(c0394Hh, c0394Hh.A04());
        while (true) {
            int r5 = C0390Hd.A04(bArr, r9, r6, this.A0C);
            if (r5 == r6) {
                break;
            }
            int r4 = c0394Hh.A00[r5 + 3] & 255;
            if (!this.A07) {
                int r1 = r5 - r9;
                if (r1 > 0) {
                    this.A0B.A01(bArr, r9, r5);
                }
                if (this.A0B.A02(r4, r1 < 0 ? -r1 : 0)) {
                    Pair<Format, Long> pairA00 = A00(this.A0B, this.A06);
                    this.A05.A5j((Format) pairA00.first);
                    this.A00 = ((Long) pairA00.second).longValue();
                    this.A07 = true;
                }
            }
            if (r4 == 0 || r4 == 179) {
                int r10 = r6 - r5;
                if (this.A0A && this.A08 && this.A07) {
                    this.A05.AEs(this.A03, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - r10, r10, null);
                }
                boolean z = this.A0A;
                if (!z || this.A08) {
                    this.A02 = this.A04 - ((long) r10);
                    long j = this.A01;
                    if (j == -9223372036854775807L) {
                        j = z ? this.A03 + this.A00 : 0L;
                    }
                    this.A03 = j;
                    this.A09 = false;
                    this.A01 = -9223372036854775807L;
                    this.A0A = true;
                }
                this.A08 = r4 == 0;
            } else if (r4 == 184) {
                this.A09 = true;
            }
            r9 = r5 + 3;
        }
        if (!this.A07) {
            this.A0B.A01(bArr, r9, r6);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void A4l(InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        c0288Cu.A05();
        this.A06 = c0288Cu.A04();
        this.A05 = interfaceC0260Bc.AFx(c0288Cu.A03(), 2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void ADj(long j, boolean z) {
        this.A01 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0278Cg
    public final void AEv() {
        C0390Hd.A0B(this.A0C);
        this.A0B.A00();
        this.A04 = 0L;
        this.A0A = false;
    }
}
