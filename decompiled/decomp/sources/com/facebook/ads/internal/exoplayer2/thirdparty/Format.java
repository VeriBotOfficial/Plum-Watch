package com.facebook.ads.internal.exoplayer2.thirdparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;
import com.facebook.ads.redexgen.X.C0409Hx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Format implements Parcelable {
    public static byte[] A0R;
    public static String[] A0S = {"GkCJdc4gcEDyhSrmAvmdIhMcpgWdcGAD", "P7wJti8h4DQilFv1", "JfTD4DJXTv4PkONbD5mKaVW4fPbL8TvR", "vxuFoFca8hdNpr1LxNr2zKx53RimwM0h", "bhZpzqqZQOeAHwzqKdvv0PgUhXvz16sV", "CbjUY4sgiKfKafV0T546ZMOdyjpyhZSd", "yWUjvB0PPIH7", "Rw2LdMGLtrNyL7BxoibJQnsrtGr9rdxr"};
    public static final Parcelable.Creator<Format> CREATOR;
    public int A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final long A0G;
    public final DrmInitData A0H;
    public final Metadata A0I;
    public final ColorInfo A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final List<byte[]> A0P;
    public final byte[] A0Q;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 42 out of bounds for length 35
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public Format(String str, String str2, String str3, String str4, int r12, int r13, int r14, int r15, float f, int r17, float f2, byte[] bArr, int r20, ColorInfo colorInfo, int r22, int r23, int r24, int r25, int r26, int r27, String str5, int r29, long j, List<byte[]> list, DrmInitData drmInitData, Metadata metadata) {
        int r6 = r17;
        float f3 = f2;
        List<byte[]> list2 = list;
        int r3 = r26;
        int r4 = r25;
        this.A0M = str;
        this.A0L = str2;
        this.A0O = str3;
        this.A0K = str4;
        this.A04 = r12;
        this.A09 = r13;
        this.A0F = r14;
        this.A08 = r15;
        this.A01 = f;
        this.A0B = r6 == -1 ? 0 : r6;
        this.A02 = f3 == -1.0f ? 1.0f : f3;
        this.A0Q = bArr;
        this.A0E = r20;
        this.A0J = colorInfo;
        this.A05 = r22;
        this.A0C = r23;
        this.A0A = r24;
        this.A06 = r4 == -1 ? 0 : r4;
        this.A07 = r3 == -1 ? 0 : r3;
        this.A0D = r27;
        this.A0N = str5;
        this.A03 = r29;
        this.A0G = j;
        this.A0P = list2 == null ? Collections.emptyList() : list2;
        this.A0H = drmInitData;
        this.A0I = metadata;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A07(String str, String str2, String str3, int r11, int r12, int r13, int r14, List<byte[]> list, DrmInitData drmInitData, int r17, String str4) {
        return A06(str, str2, str3, r11, r12, r13, r14, -1, list, drmInitData, r17, str4);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 39 out of bounds for length 39
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Format A09(String str, String str2, String str3, int r31, int r32, String str4, int r34, DrmInitData drmInitData, long j, List<byte[]> list) {
        return new Format(str, null, str2, str3, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, str4, r34, j, list, drmInitData, null);
    }

    public static String A0C(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0R, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0R = new byte[]{-64, -76, -91, -103, -44, -70, -29, -26, -31, -43, -24, -100, -4, -56, 7, -42, -54, 5};
    }

    static {
        A0D();
        CREATOR = new Parcelable.Creator<Format>() { // from class: com.facebook.ads.redexgen.X.9V
            /* JADX INFO: Access modifiers changed from: private */
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final Format createFromParcel(Parcel parcel) {
                return new Format(parcel);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
            public final Format[] newArray(int r2) {
                return new Format[r2];
            }
        };
    }

    public Format(Parcel parcel) {
        this.A0M = parcel.readString();
        this.A0L = parcel.readString();
        this.A0O = parcel.readString();
        this.A0K = parcel.readString();
        this.A04 = parcel.readInt();
        this.A09 = parcel.readInt();
        this.A0F = parcel.readInt();
        this.A08 = parcel.readInt();
        this.A01 = parcel.readFloat();
        this.A0B = parcel.readInt();
        this.A02 = parcel.readFloat();
        boolean hasProjectionData = C0409Hx.A0f(parcel);
        this.A0Q = hasProjectionData ? parcel.createByteArray() : null;
        this.A0E = parcel.readInt();
        this.A0J = (ColorInfo) parcel.readParcelable(ColorInfo.class.getClassLoader());
        this.A05 = parcel.readInt();
        this.A0C = parcel.readInt();
        this.A0A = parcel.readInt();
        this.A06 = parcel.readInt();
        this.A07 = parcel.readInt();
        this.A0D = parcel.readInt();
        this.A0N = parcel.readString();
        this.A03 = parcel.readInt();
        this.A0G = parcel.readLong();
        int r3 = parcel.readInt();
        this.A0P = new ArrayList(r3);
        for (int i = 0; i < r3; i++) {
            this.A0P.add(parcel.createByteArray());
        }
        this.A0H = (DrmInitData) parcel.readParcelable(DrmInitData.class.getClassLoader());
        this.A0I = (Metadata) parcel.readParcelable(Metadata.class.getClassLoader());
    }

    public static Format A00(String str, String str2, int r3, String str3) {
        return A01(str, str2, r3, str3, null);
    }

    public static Format A01(String str, String str2, int r13, String str3, DrmInitData drmInitData) {
        return A09(str, str2, null, -1, r13, str3, -1, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format A02(String str, String str2, long j) {
        return new Format(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, j, null, null, null);
    }

    public static Format A03(String str, String str2, String str3, int r17, int r18, int r19, int r20, float f, List<byte[]> list, int r23, float f2, DrmInitData drmInitData) {
        return A04(str, str2, str3, r17, r18, r19, r20, f, list, r23, f2, null, -1, null, drmInitData);
    }

    public static Format A04(String str, String str2, String str3, int r31, int r32, int r33, int r34, float f, List<byte[]> list, int r37, float f2, byte[] bArr, int r40, ColorInfo colorInfo, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, r31, r32, r33, r34, f, r37, f2, bArr, r40, colorInfo, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    public static Format A05(String str, String str2, String str3, int r31, int r32, int r33, int r34, int r35, int r36, int r37, List<byte[]> list, DrmInitData drmInitData, int r40, String str4, Metadata metadata) {
        return new Format(str, null, str2, str3, r31, r32, -1, -1, -1.0f, -1, -1.0f, null, -1, null, r33, r34, r35, r36, r37, r40, str4, -1, Long.MAX_VALUE, list, drmInitData, metadata);
    }

    public static Format A06(String str, String str2, String str3, int r18, int r19, int r20, int r21, int r22, List<byte[]> initializationData, DrmInitData drmInitData, int r25, String str4) {
        return A05(str, str2, str3, r18, r19, r20, r21, r22, -1, -1, initializationData, drmInitData, r25, str4, null);
    }

    public static Format A08(String str, String str2, String str3, int r14, int r15, String str4, int r17, DrmInitData drmInitData) {
        return A09(str, str2, str3, r14, r15, str4, r17, drmInitData, Long.MAX_VALUE, Collections.emptyList());
    }

    public static Format A0A(String str, String str2, String str3, int r31, int r32, List<byte[]> list, String str4, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, r32, str4, -1, Long.MAX_VALUE, list, drmInitData, null);
    }

    public static Format A0B(String str, String str2, String str3, int r31, DrmInitData drmInitData) {
        return new Format(str, null, str2, str3, r31, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, drmInitData, null);
    }

    public final int A0E() {
        int r0;
        int r2 = this.A0F;
        if (r2 == -1 || (r0 = this.A08) == -1) {
            return -1;
        }
        return r2 * r0;
    }

    public final Format A0F(int r46) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, r46, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0G(int r48, int r49) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, r48, r49, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0H(long j) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, j, this.A0P, this.A0H, this.A0I);
    }

    public final Format A0I(DrmInitData drmInitData) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, drmInitData, this.A0I);
    }

    public final Format A0J(Metadata metadata) {
        return new Format(this.A0M, this.A0L, this.A0O, this.A0K, this.A04, this.A09, this.A0F, this.A08, this.A01, this.A0B, this.A02, this.A0Q, this.A0E, this.A0J, this.A05, this.A0C, this.A0A, this.A06, this.A07, this.A0D, this.A0N, this.A03, this.A0G, this.A0P, this.A0H, metadata);
    }

    public final boolean A0K(Format format) {
        if (this.A0P.size() != format.A0P.size()) {
            return false;
        }
        int r3 = 0;
        while (true) {
            List<byte[]> list = this.A0P;
            if (A0S[3].charAt(4) == '0') {
                throw new RuntimeException();
            }
            A0S[2] = "uHGTVrJUseEQDWcSJLRyHn1PY5AFGLRu";
            int i = list.size();
            if (r3 < i) {
                if (!Arrays.equals(this.A0P.get(r3), format.A0P.get(r3))) {
                    return false;
                }
                r3++;
            } else {
                return true;
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x013b  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:75:0x015b  */
    public final boolean equals(Object obj) {
        String str;
        ColorInfo colorInfo;
        String[] strArr;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        if (this.A04 == format.A04 && this.A09 == format.A09) {
            int r3 = this.A0F;
            if (A0S[4].charAt(8) != '9') {
                A0S[3] = "YrEQPEqu2GB6vlsdXjmJSeOGWAWP5tGQ";
                if (r3 == format.A0F && this.A08 == format.A08 && this.A01 == format.A01 && this.A0B == format.A0B && this.A02 == format.A02 && this.A0E == format.A0E) {
                    int r4 = this.A05;
                    if (A0S[2].charAt(6) == 'J') {
                        A0S[5] = "dtmGMsl47Kb3ocf3vaQ48H6EwFmy0d0E";
                        if (r4 == format.A05 && this.A0C == format.A0C && this.A0A == format.A0A && this.A06 == format.A06 && this.A07 == format.A07 && this.A0G == format.A0G && this.A0D == format.A0D) {
                            String str2 = this.A0M;
                            String[] strArr2 = A0S;
                            if (strArr2[0].charAt(28) != strArr2[7].charAt(28)) {
                                A0S[6] = "6Jv3P6Xd4u6L";
                                if (C0409Hx.A0g(str2, format.A0M)) {
                                    if (C0409Hx.A0g(this.A0N, format.A0N) && this.A03 == format.A03) {
                                        str = this.A0L;
                                        if (A0S[6].length() != 12) {
                                            String[] strArr3 = A0S;
                                            strArr3[0] = "f4qynKSZGBMQmFS8yoPbqVTy60hYeCHe";
                                            strArr3[7] = "pyecG5gqeuRBtn7wAU0OCN03CmXuXhcb";
                                            if (C0409Hx.A0g(str, format.A0L)) {
                                                if (C0409Hx.A0g(this.A0O, format.A0O) && C0409Hx.A0g(this.A0K, format.A0K) && C0409Hx.A0g(this.A0H, format.A0H) && C0409Hx.A0g(this.A0I, format.A0I)) {
                                                    colorInfo = this.A0J;
                                                    strArr = A0S;
                                                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                                                        A0S[4] = "rye8QllKI3Tp3xq4xqdTraq6YPVl5KkX";
                                                        if (!C0409Hx.A0g(colorInfo, format.A0J) && Arrays.equals(this.A0Q, format.A0Q) && A0K(format)) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            A0S[2] = "P2mIdYJpvo0SLqii3TvA33Xjwdry7qiI";
                                            if (C0409Hx.A0g(str, format.A0L)) {
                                                if (C0409Hx.A0g(this.A0O, format.A0O)) {
                                                    colorInfo = this.A0J;
                                                    strArr = A0S;
                                                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                                                        A0S[4] = "rye8QllKI3Tp3xq4xqdTraq6YPVl5KkX";
                                                        if (!C0409Hx.A0g(colorInfo, format.A0J)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                A0S[1] = "9bj8jGrex8FoihHu";
                                if (C0409Hx.A0g(str2, format.A0M)) {
                                    if (C0409Hx.A0g(this.A0N, format.A0N)) {
                                        str = this.A0L;
                                        if (A0S[6].length() != 12) {
                                            String[] strArr4 = A0S;
                                            strArr4[0] = "f4qynKSZGBMQmFS8yoPbqVTy60hYeCHe";
                                            strArr4[7] = "pyecG5gqeuRBtn7wAU0OCN03CmXuXhcb";
                                            if (C0409Hx.A0g(str, format.A0L)) {
                                                if (C0409Hx.A0g(this.A0O, format.A0O)) {
                                                    colorInfo = this.A0J;
                                                    strArr = A0S;
                                                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                                                        A0S[4] = "rye8QllKI3Tp3xq4xqdTraq6YPVl5KkX";
                                                        if (!C0409Hx.A0g(colorInfo, format.A0J)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            A0S[2] = "P2mIdYJpvo0SLqii3TvA33Xjwdry7qiI";
                                            if (C0409Hx.A0g(str, format.A0L)) {
                                                if (C0409Hx.A0g(this.A0O, format.A0O)) {
                                                    colorInfo = this.A0J;
                                                    strArr = A0S;
                                                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                                                        A0S[4] = "rye8QllKI3Tp3xq4xqdTraq6YPVl5KkX";
                                                        if (!C0409Hx.A0g(colorInfo, format.A0J)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            int r1 = 17 * 31;
            String str = this.A0M;
            int result = str == null ? 0 : str.hashCode();
            int result2 = (r1 + result) * 31;
            String str2 = this.A0L;
            int result3 = (result2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.A0O;
            int result4 = str3 == null ? 0 : str3.hashCode();
            int result5 = (result3 + result4) * 31;
            String str4 = this.A0K;
            int result6 = (result5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            int result7 = this.A04;
            int result8 = (((result6 + result7) * 31) + this.A0F) * 31;
            int result9 = this.A08;
            int result10 = (((result8 + result9) * 31) + this.A05) * 31;
            int result11 = this.A0C;
            int result12 = (result10 + result11) * 31;
            String str5 = this.A0N;
            int result13 = (result12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            int result14 = this.A03;
            int result15 = (result13 + result14) * 31;
            DrmInitData drmInitData = this.A0H;
            int result16 = (result15 + (drmInitData == null ? 0 : drmInitData.hashCode())) * 31;
            Metadata metadata = this.A0I;
            this.A00 = result16 + (metadata != null ? metadata.hashCode() : 0);
        }
        return this.A00;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(A0C(5, 7, 69)).append(this.A0M);
        String strA0C = A0C(0, 2, 101);
        return sbAppend.append(strA0C).append(this.A0L).append(strA0C).append(this.A0O).append(strA0C).append(this.A04).append(strA0C).append(this.A0N).append(A0C(2, 3, 74)).append(this.A0F).append(strA0C).append(this.A08).append(strA0C).append(this.A01).append(A0C(14, 4, 123)).append(this.A05).append(strA0C).append(this.A0C).append(A0C(12, 2, 112)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int r6) {
        parcel.writeString(this.A0M);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0O);
        parcel.writeString(this.A0K);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A09);
        parcel.writeInt(this.A0F);
        parcel.writeInt(this.A08);
        parcel.writeFloat(this.A01);
        parcel.writeInt(this.A0B);
        parcel.writeFloat(this.A02);
        C0409Hx.A0V(parcel, this.A0Q != null);
        byte[] bArr = this.A0Q;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.A0E);
        parcel.writeParcelable(this.A0J, r6);
        parcel.writeInt(this.A05);
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A0D);
        parcel.writeString(this.A0N);
        parcel.writeInt(this.A03);
        parcel.writeLong(this.A0G);
        int i = this.A0P.size();
        parcel.writeInt(i);
        for (int r1 = 0; r1 < i; r1++) {
            parcel.writeByteArray(this.A0P.get(r1));
        }
        parcel.writeParcelable(this.A0H, 0);
        parcel.writeParcelable(this.A0I, 0);
    }
}
