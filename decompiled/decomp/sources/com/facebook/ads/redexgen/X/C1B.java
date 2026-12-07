package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1B extends C3E implements HY {
    public static byte[] A0E;
    public static String[] A0F = {"2QlMa6qwn7PgdSN4l85jvs7nWajl1MES", "7IDLWOxlh1sFSIB31zRzFYQ7PMnWp72Y", "sIqK", "BoflpFUQeBwwM6pd17Qd", "rQg4TubfQMsXj8fsx3Kc9qFAo71Wl6cI", "0mBM", "Xb0wUTlMwSXhcbJOEuklFsawZUYnk", "6gVYRFlBQUgMJoz7eJC1LBuasB8Ybt5d"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final AQ A0C;
    public final AW A0D;

    public static String A04(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{37, 39, 50, 68, 57, 47, 41, 68, 11, 11, 9, 68, 14, 15, 9, 6, 4, 17, 103, 46, 38, 38, 46, 37, 44, 103, 59, 40, 62, 103, 45, 44, 42, 38, 45, 44, 59, 111, 96, 106, 124, 97, 103, 106, 32, 125, 97, 104, 122, 121, 111, 124, 107, 32, 98, 107, 111, 96, 108, 111, 109, 101, 108, 120, 105, 100, 98, 34, 127, 108, 122, 61, 54, 63, 48, 48, 59, 50, 115, 61, 49, 43, 48, 42, 59, 54, 33, 60, 63, 39, 54, 13, 0, 23, 10, 20, 9, 17, 0, 82, 94, 71, 18, 86, 81, 79, 74, 75, 18, 76, 86, 69, 90, 3, 7, 3, 11, 47, 45, 54, 48, 45, 54, 43, 38, 125, 111, 99, 126, 98, 107, 35, 124, 111, 122, 107, 29, 15, 3, 29, 27, 0, 9, 72, 87, 64, 93, 84, 94, 70, 87};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C1B(Context context, D4 d4, BK<X6> bk, boolean z, Handler handler, AR ar, AC ac, AJ... ajArr) {
        this(context, d4, bk, z, handler, ar, new XL(ac, ajArr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C1B(Context context, D4 d4, BK<X6> bk, boolean z, Handler handler, AR ar, AW aw) {
        super(1, d4, bk, z);
        this.A0B = context.getApplicationContext();
        this.A0D = aw;
        this.A0C = new AQ(handler, ar);
        aw.AFJ(new XJ(this));
    }

    private int A00(C0292Cy c0292Cy, Format format) {
        PackageManager packageManager;
        if (C0409Hx.A02 < 24 && A04(15, 22, 10).equals(c0292Cy.A02)) {
            boolean z = true;
            if (C0409Hx.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null) {
                boolean needsRawDecoderWorkaround = packageManager.hasSystemFeature(A04(37, 25, 77));
                if (needsRawDecoderWorkaround) {
                    z = false;
                }
            }
            if (z) {
                return -1;
            }
        }
        return format.A09;
    }

    private final int A01(C0292Cy c0292Cy, Format format, Format[] formatArr) {
        int maxInputSize = A00(c0292Cy, format);
        return maxInputSize;
    }

    private final MediaFormat A02(Format format, String str, int r7) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(113, 4, 45), str);
        mediaFormat.setInteger(A04(71, 13, 29), format.A05);
        mediaFormat.setInteger(A04(125, 11, 77), format.A0C);
        DA.A06(mediaFormat, format.A0P);
        DA.A04(mediaFormat, A04(99, 14, 124), r7);
        if (C0409Hx.A02 >= 23) {
            mediaFormat.setInteger(A04(117, 8, 28), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long jA6Y = this.A0D.A6Y(A8q());
        if (jA6Y != Long.MIN_VALUE) {
            if (!this.A08) {
                long newCurrentPositionUs = this.A05;
                jA6Y = Math.max(newCurrentPositionUs, jA6Y);
            }
            this.A05 = jA6Y;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (C0409Hx.A02 < 24 && A04(0, 15, 41).equals(str)) {
            if (A04(136, 7, 45).equals(C0409Hx.A05)) {
                if (!C0409Hx.A03.startsWith(A04(143, 8, 113)) && !C0409Hx.A03.startsWith(A04(84, 7, 16))) {
                    boolean zStartsWith = C0409Hx.A03.startsWith(A04(91, 8, 38));
                    if (A0F[0].charAt(11) == 'E') {
                        throw new RuntimeException();
                    }
                    A0F[7] = "opGrTNmI0QvRBzLgsKXfoISibxDPDheH";
                    if (zStartsWith) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int r1 = C0387Ha.A00(str);
        return r1 != 0 && this.A0D.A8p(r1);
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.AbstractC0299Dl
    public final void A12() {
        try {
            this.A0D.AEO();
            try {
                super.A12();
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                String[] strArr = A0F;
                if (strArr[5].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                A0F[0] = "oD9vMZ2y7vvHJ8P8Vn8jWHJMMQFHYWzQ";
            } catch (Throwable th) {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                super.A12();
                throw th2;
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.AbstractC0299Dl
    public final void A13() {
        super.A13();
        this.A0D.ADs();
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.AbstractC0299Dl
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.AbstractC0299Dl
    public final void A15(long j, boolean z) throws C9K {
        super.A15(j, z);
        this.A0D.reset();
        this.A05 = j;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.AbstractC0299Dl
    public final void A16(boolean z) throws C9K {
        super.A16(z);
        this.A0C.A05(this.A0U);
        int r1 = A11().A00;
        if (r1 != 0) {
            this.A0D.A5R(r1);
        } else {
            this.A0D.A54();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final int A1A(MediaCodec mediaCodec, C0292Cy c0292Cy, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[PHI: r1
  0x00bd: PHI (r1v7 'tunnelingSupport' int) = (r1v5 'tunnelingSupport' int), (r1v10 'tunnelingSupport' int) binds: [B:61:0x00db, B:48:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BK != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.X.C3E
    public final int A1B(D4 d4, BK<X6> bk, Format format) throws D7 {
        int tunnelingSupport;
        String str = format.A0O;
        boolean z = false;
        if (!C0387Ha.A09(str)) {
            return 0;
        }
        int r13 = C0409Hx.A02 >= 21 ? 32 : 0;
        boolean zA0x = AbstractC0299Dl.A0x(bk, format.A0H);
        int r11 = 4;
        if (zA0x) {
            boolean supportsFormatDrm = A09(str);
            if (A0F[0].charAt(11) == 69) {
                throw new RuntimeException();
            }
            A0F[7] = "6sleKLNQpbvHoKVWyK7EUP7qImvC8hiJ";
            if (supportsFormatDrm && d4.A7U() != null) {
                return r13 | 8 | 4;
            }
        }
        String mimeType = A04(62, 9, 78);
        if ((mimeType.equals(str) && !this.A0D.A8p(format.A0A)) || !this.A0D.A8p(2)) {
            return 1;
        }
        boolean requiresSecureDecryption = false;
        DrmInitData drmInitData = format.A0H;
        if (drmInitData != null) {
            for (int tunnelingSupport2 = 0; tunnelingSupport2 < drmInitData.A01; tunnelingSupport2++) {
                requiresSecureDecryption |= drmInitData.A01(tunnelingSupport2).A03;
            }
        }
        C0292Cy c0292CyA6f = d4.A6f(str, requiresSecureDecryption);
        if (c0292CyA6f == null) {
            return (!requiresSecureDecryption || d4.A6f(str, false) == null) ? 1 : 2;
        }
        if (!zA0x) {
            return 2;
        }
        if (C0409Hx.A02 >= 21) {
            int r6 = format.A0C;
            if (A0F[7].charAt(27) != 51) {
                String[] strArr = A0F;
                strArr[6] = "YbsTws3ypMFNM7ai4KKw1OCVUgQ1r";
                strArr[3] = "Svs1q3oiD8cOh72XtRNv";
                tunnelingSupport = -1;
                if (r6 != -1) {
                    if (c0292CyA6f.A0G(format.A0C)) {
                    }
                }
            } else {
                tunnelingSupport = -1;
                if (r6 != -1) {
                    if (c0292CyA6f.A0G(format.A0C)) {
                    }
                }
            }
            if (format.A05 == tunnelingSupport || c0292CyA6f.A0F(format.A05)) {
                z = true;
            }
        } else {
            z = true;
        }
        if (!z) {
            r11 = 3;
        }
        return r13 | 8 | r11;
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final C0292Cy A1E(D4 d4, Format format, boolean z) throws D7 {
        C0292Cy passthroughDecoderInfo;
        if (A09(format.A0O) && (passthroughDecoderInfo = d4.A7U()) != null) {
            return passthroughDecoderInfo;
        }
        return super.A1E(d4, format, z);
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1H() throws C9K {
        try {
            this.A0D.ADt();
        } catch (AV e) {
            throw C9K.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1K(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C9K {
        int i;
        int[] r7;
        int encoding;
        MediaFormat mediaFormat2 = this.A06;
        if (mediaFormat2 != null) {
            String string = mediaFormat2.getString(A04(113, 4, 45));
            String[] strArr = A0F;
            if (strArr[5].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[5] = "rkxX";
            strArr2[2] = "9ODr";
            i = C0387Ha.A00(string);
            mediaFormat = this.A06;
        } else {
            i = this.A04;
        }
        int integer = mediaFormat.getInteger(A04(71, 13, 29));
        int integer2 = mediaFormat.getInteger(A04(125, 11, 77));
        if (this.A09 && integer == 6 && (encoding = this.A00) < 6) {
            r7 = new int[encoding];
            for (int r1 = 0; r1 < encoding; r1++) {
                r7[r1] = r1;
            }
        } else {
            r7 = null;
        }
        try {
            this.A0D.A4M(i, integer, integer2, 0, r7, this.A02, this.A03);
        } catch (AS e) {
            throw C9K.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1L(Format format) throws C9K {
        int r0;
        super.A1L(format);
        this.A0C.A03(format);
        if (A04(62, 9, 78).equals(format.A0O)) {
            r0 = format.A0A;
        } else {
            r0 = 2;
        }
        this.A04 = r0;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1M(XE xe) {
        if (this.A07 && !xe.A03()) {
            if (Math.abs(xe.A00 - this.A05) > 500000) {
                this.A05 = xe.A00;
            }
            this.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1N(C0292Cy c0292Cy, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c0292Cy, format, A19());
        this.A09 = A08(c0292Cy.A02);
        this.A0A = c0292Cy.A04;
        MediaFormat mediaFormatA02 = A02(format, c0292Cy.A01 == null ? A04(62, 9, 78) : c0292Cy.A01, this.A01);
        mediaCodec.configure(mediaFormatA02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = mediaFormatA02;
            String strA04 = A04(113, 4, 45);
            String codecMimeType = format.A0O;
            mediaFormatA02.setString(strA04, codecMimeType);
            return;
        }
        this.A06 = null;
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A1O(String str, long j, long j2) {
        this.A0C.A06(str, j, j2);
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final boolean A1P(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int r10, int r11, long j3, boolean z) throws Exception {
        if (this.A0A && (r11 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(r10, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(r10, false);
            this.A0U.A08++;
            this.A0D.A8K();
            return true;
        }
        try {
            if (!this.A0D.A8H(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(r10, false);
            this.A0U.A06++;
            return true;
        } catch (AT | AV e) {
            throw C9K.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0299Dl, com.facebook.ads.redexgen.X.XS
    public final HY A7F() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.HY
    public final C02149f A7Z() {
        return this.A0D.A7Z();
    }

    @Override // com.facebook.ads.redexgen.X.HY
    public final long A7c() {
        if (A7t() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0299Dl, com.facebook.ads.redexgen.X.InterfaceC02239p
    public final void A8L(int r3, Object obj) throws C9K {
        switch (r3) {
            case 2:
                this.A0D.setVolume(((Float) obj).floatValue());
                break;
            case 3:
                this.A0D.AF8((AB) obj);
                break;
            default:
                super.A8L(r3, obj);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.XS
    public final boolean A8q() {
        return super.A8q() && this.A0D.A8q();
    }

    @Override // com.facebook.ads.redexgen.X.C3E, com.facebook.ads.redexgen.X.XS
    public final boolean A90() {
        return this.A0D.A8P() || super.A90();
    }

    @Override // com.facebook.ads.redexgen.X.HY
    public final C02149f AFP(C02149f c02149f) {
        return this.A0D.AFP(c02149f);
    }
}
