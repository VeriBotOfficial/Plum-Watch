package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0353Fp {
    public static byte[] A07;
    public static String[] A08 = {"qcU5l5rVDanZ0IBZnB67EILhI18GgdFe", "32XpuNghlFeF4zyqPL948gmCUNCGk", "bftD5DkqR73p2Uf2yBhEF5T9UOvyv9s", "0", "qryxRa4yOsFNWhLtu25s3YxhDLRy", "", "tLr9RBWs5E21", "UeFN6nMF8sjHvHxScJIKm37Ehl9oCVg2"};
    public static final byte[] A09;
    public static final byte[] A0A;
    public static final byte[] A0B;
    public Bitmap A00;
    public final Canvas A01;
    public final Paint A02;
    public final Paint A03;
    public final C0346Fh A04;
    public final Fi A05;
    public final C0352Fo A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0346Fh A04(C0393Hg c0393Hg, int r18) {
        int[] r17;
        int r9;
        int r13;
        int r12;
        int r0;
        int r1 = 8;
        int r11 = c0393Hg.A04(8);
        c0393Hg.A08(8);
        int r16 = r18 - 2;
        int[] r10 = A0F();
        int[] r7 = A0G();
        int[] r6 = A0H();
        while (r16 > 0) {
            int r19 = c0393Hg.A04(r1);
            int r3 = c0393Hg.A04(r1);
            int r2 = r16 - 2;
            if ((r3 & 128) != 0) {
                r17 = r10;
            } else {
                r17 = (r3 & 64) != 0 ? r7 : r6;
            }
            if ((r3 & 1) != 0) {
                r9 = c0393Hg.A04(r1);
                r13 = c0393Hg.A04(r1);
                r12 = c0393Hg.A04(r1);
                r0 = c0393Hg.A04(r1);
                r16 = r2 - 4;
            } else {
                r9 = c0393Hg.A04(6) << 2;
                r13 = c0393Hg.A04(4) << 4;
                r12 = c0393Hg.A04(4) << 4;
                r0 = c0393Hg.A04(2) << 6;
                r16 = r2 - 2;
            }
            if (r9 == 0) {
                r13 = 0;
                r12 = 0;
                r0 = 255;
            }
            r17[r19] = A00((byte) (255 - (r0 & 255)), C0409Hx.A06((int) (((double) r9) + (((double) (r13 - 128)) * 1.402d)), 0, 255), C0409Hx.A06((int) ((((double) r9) - (((double) (r12 - 128)) * 0.34414d)) - (((double) (r13 - 128)) * 0.71414d)), 0, 255), C0409Hx.A06((int) (((double) r9) + (((double) (r12 - 128)) * 1.772d)), 0, 255));
            r1 = 8;
        }
        return new C0346Fh(r11, r10, r7, r6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Fi A05(C0393Hg c0393Hg) {
        int r4;
        int r6;
        int r7;
        int r5;
        c0393Hg.A08(4);
        boolean zA0F = c0393Hg.A0F();
        c0393Hg.A08(3);
        int r2 = c0393Hg.A04(16);
        int r3 = c0393Hg.A04(16);
        if (zA0F) {
            r4 = c0393Hg.A04(16);
            r5 = c0393Hg.A04(16);
            r6 = c0393Hg.A04(16);
            r7 = c0393Hg.A04(16);
        } else {
            r4 = 0;
            r6 = 0;
            r7 = r3;
            r5 = r2;
        }
        return new Fi(r2, r3, r4, r5, r6, r7);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0350Fm A08(C0393Hg c0393Hg, int r26) {
        int r1 = 8;
        int r10 = c0393Hg.A04(8);
        c0393Hg.A08(4);
        boolean zA0F = c0393Hg.A0F();
        c0393Hg.A08(3);
        int r12 = c0393Hg.A04(16);
        int r13 = c0393Hg.A04(16);
        int r14 = c0393Hg.A04(3);
        int r15 = c0393Hg.A04(3);
        c0393Hg.A08(2);
        int r16 = c0393Hg.A04(8);
        int r17 = c0393Hg.A04(8);
        int r18 = c0393Hg.A04(4);
        int r19 = c0393Hg.A04(2);
        c0393Hg.A08(2);
        int r9 = r26 - 10;
        SparseArray sparseArray = new SparseArray();
        while (r9 > 0) {
            int r7 = c0393Hg.A04(16);
            int r6 = c0393Hg.A04(2);
            int r22 = c0393Hg.A04(2);
            int r23 = c0393Hg.A04(12);
            c0393Hg.A08(4);
            int r24 = c0393Hg.A04(12);
            r9 -= 6;
            int r25 = 0;
            int r27 = 0;
            if (r6 == 1 || r6 == 2) {
                r25 = c0393Hg.A04(r1);
                r27 = c0393Hg.A04(r1);
                r9 -= 2;
            }
            sparseArray.put(r7, new C0351Fn(r6, r22, r23, r24, r25, r27));
            r1 = 8;
        }
        return new C0350Fm(r10, zA0F, r12, r13, r14, r15, r16, r17, r18, r19, sparseArray);
    }

    public static String A09(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{18, 55, 34, 55, 118, 48, 63, 51, 58, 50, 118, 58, 51, 56, 49, 34, 62, 118, 51, 46, 53, 51, 51, 50, 37, 118, 58, 63, 59, 63, 34, 106, 88, 76, 126, 79, 92, 93, 75, 92};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final List<FV> A0I(byte[] bArr, int r27) {
        C0393Hg c0393Hg = new C0393Hg(bArr, r27);
        while (c0393Hg.A01() >= 48 && c0393Hg.A04(8) == 15) {
            A0C(c0393Hg, this.A06);
        }
        if (this.A06.A01 == null) {
            return Collections.emptyList();
        }
        Fi fi = this.A06.A00 != null ? this.A06.A00 : this.A05;
        if (this.A00 == null || fi.A05 + 1 != this.A00.getWidth() || fi.A00 + 1 != this.A00.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(fi.A05 + 1, fi.A00 + 1, Bitmap.Config.ARGB_8888);
            this.A00 = bitmapCreateBitmap;
            this.A01.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<C0349Fl> sparseArray = this.A06.A01.A03;
        for (int r1 = 0; r1 < sparseArray.size(); r1++) {
            C0349Fl c0349FlValueAt = sparseArray.valueAt(r1);
            C0350Fm c0350Fm = this.A06.A08.get(sparseArray.keyAt(r1));
            int r5 = c0349FlValueAt.A00 + fi.A02;
            int r4 = c0349FlValueAt.A01 + fi.A04;
            this.A01.clipRect(r5, r4, Math.min(c0350Fm.A08 + r5, fi.A01), Math.min(c0350Fm.A02 + r4, fi.A03), Region.Op.REPLACE);
            C0346Fh c0346Fh = this.A06.A06.get(c0350Fm.A00);
            if (c0346Fh == null && (c0346Fh = this.A06.A04.get(c0350Fm.A00)) == null) {
                c0346Fh = this.A04;
            }
            SparseArray<C0351Fn> sparseArray2 = c0350Fm.A09;
            for (int r12 = 0; r12 < sparseArray2.size(); r12++) {
                int r8 = sparseArray2.keyAt(r12);
                C0351Fn c0351FnValueAt = sparseArray2.valueAt(r12);
                C0347Fj c0347Fj = this.A06.A07.get(r8);
                String[] strArr = A08;
                if (strArr[0].charAt(24) == strArr[7].charAt(24)) {
                    throw new RuntimeException();
                }
                A08[1] = "0wDldquZfVkccfOmGfzJ1HL0d6oT0";
                if (c0347Fj == null) {
                    c0347Fj = this.A06.A05.get(r8);
                }
                if (c0347Fj != null) {
                    A0B(c0347Fj, c0346Fh, c0350Fm.A01, r5 + c0351FnValueAt.A02, r4 + c0351FnValueAt.A05, c0347Fj.A01 ? null : this.A02, this.A01);
                }
            }
            if (c0350Fm.A0A) {
                this.A03.setColor(c0350Fm.A01 == 3 ? c0346Fh.A03[c0350Fm.A07] : c0350Fm.A01 == 2 ? c0346Fh.A02[c0350Fm.A06] : c0346Fh.A01[c0350Fm.A05]);
                this.A01.drawRect(r5, r4, c0350Fm.A08 + r5, c0350Fm.A02 + r4, this.A03);
            }
            arrayList.add(new FV(Bitmap.createBitmap(this.A00, r5, r4, c0350Fm.A08, c0350Fm.A02), r5 / fi.A05, 0, r4 / fi.A00, 0, c0350Fm.A08 / fi.A05, c0350Fm.A02 / fi.A00));
            this.A01.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    static {
        A0A();
        A09 = new byte[]{0, 7, 8, 15};
        A0A = new byte[]{0, 119, -120, -1};
        A0B = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    }

    public C0353Fp(int r9, int r10) {
        Paint paint = new Paint();
        this.A02 = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.A03 = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.A01 = new Canvas();
        this.A05 = new Fi(719, 575, 0, 719, 0, 575);
        this.A04 = new C0346Fh(0, A0F(), A0G(), A0H());
        this.A06 = new C0352Fo(r9, r10);
    }

    public static int A00(int r1, int r2, int r3, int r4) {
        return (r1 << 24) | (r2 << 16) | (r3 << 8) | r4;
    }

    public static int A01(C0393Hg c0393Hg, int[] r15, byte[] bArr, int r17, int r18, Paint paint, Canvas canvas) {
        int r3 = r17;
        boolean z = false;
        do {
            int r5 = 0;
            int r6 = c0393Hg.A04(2);
            if (r6 != 0) {
                r5 = 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "cKDkKJCaTP5Z";
            } else if (c0393Hg.A0F()) {
                r5 = c0393Hg.A04(3) + 3;
                r6 = c0393Hg.A04(2);
                if (A08[1].length() == 29) {
                    A08[1] = "Xe5wyvwrL1rxQiCfD8ENREY9AaRUH";
                }
            } else if (c0393Hg.A0F()) {
                r5 = 1;
                r6 = 0;
            } else {
                switch (c0393Hg.A04(2)) {
                    case 0:
                        z = true;
                        r6 = 0;
                        break;
                    case 1:
                        r5 = 2;
                        r6 = 0;
                        break;
                    case 2:
                        r5 = c0393Hg.A04(4) + 12;
                        r6 = c0393Hg.A04(2);
                        break;
                    case 3:
                        r5 = c0393Hg.A04(8) + 29;
                        if (A08[1].length() != 29) {
                            throw new RuntimeException();
                        }
                        A08[5] = "eZC8v48u";
                        r6 = c0393Hg.A04(2);
                        break;
                    default:
                        r6 = 0;
                        break;
                }
            }
            if (r5 != 0 && paint != null) {
                if (bArr != null) {
                    r6 = bArr[r6];
                }
                paint.setColor(r15[r6]);
                canvas.drawRect(r3, r18, r3 + r5, r18 + 1, paint);
            }
            r3 += r5;
        } while (!z);
        return r3;
    }

    public static int A02(C0393Hg c0393Hg, int[] r15, byte[] bArr, int r17, int r18, Paint paint, Canvas canvas) {
        int r3 = r17;
        boolean z = false;
        do {
            int peek = 0;
            int r0 = c0393Hg.A04(4);
            if (r0 != 0) {
                peek = 1;
            } else if (!c0393Hg.A0F()) {
                int r1 = c0393Hg.A04(3);
                if (r1 != 0) {
                    peek = r1 + 2;
                    r0 = 0;
                } else {
                    z = true;
                    r0 = 0;
                }
            } else if (!c0393Hg.A0F()) {
                peek = c0393Hg.A04(2) + 4;
                r0 = c0393Hg.A04(4);
            } else {
                switch (c0393Hg.A04(2)) {
                    case 0:
                        peek = 1;
                        if (A08[1].length() == 29) {
                            String[] strArr = A08;
                            strArr[3] = "b";
                            strArr[4] = "RKCQrML1KI9i2rbeBXbE06C32ORX";
                            r0 = 0;
                        } else {
                            r0 = 0;
                        }
                        break;
                    case 1:
                        peek = 2;
                        r0 = 0;
                        break;
                    case 2:
                        peek = c0393Hg.A04(4) + 9;
                        r0 = c0393Hg.A04(4);
                        break;
                    case 3:
                        peek = c0393Hg.A04(8) + 25;
                        String[] strArr2 = A08;
                        if (strArr2[3].length() == strArr2[4].length()) {
                            throw new RuntimeException();
                        }
                        A08[6] = "tDVEwF5JbpPt";
                        r0 = c0393Hg.A04(4);
                        break;
                        break;
                    default:
                        r0 = 0;
                        break;
                }
            }
            if (peek != 0 && paint != null) {
                if (bArr != null) {
                    r0 = bArr[r0];
                }
                paint.setColor(r15[r0]);
                float f = r3;
                float f2 = r18;
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "PxagUxU0Gd3Wd2jZQY5J7se2mW8fT";
                canvas.drawRect(f, f2, r3 + peek, r18 + 1, paint);
            }
            r3 += peek;
        } while (!z);
        return r3;
    }

    public static int A03(C0393Hg c0393Hg, int[] r15, byte[] bArr, int r17, int r18, Paint paint, Canvas canvas) {
        int clutIndex;
        int r3 = r17;
        boolean z = false;
        do {
            int r0 = c0393Hg.A04(8);
            if (r0 != 0) {
                clutIndex = 1;
            } else if (!c0393Hg.A0F()) {
                clutIndex = c0393Hg.A04(7);
                if (A08[6].length() != 12) {
                    throw new RuntimeException();
                }
                A08[1] = "SuejjuLnG0h9t9VMaryqiTg33Oi2Z";
                if (clutIndex != 0) {
                    r0 = 0;
                } else {
                    z = true;
                    clutIndex = 0;
                    r0 = 0;
                }
            } else {
                clutIndex = c0393Hg.A04(7);
                r0 = c0393Hg.A04(8);
            }
            if (clutIndex != 0 && paint != null) {
                if (bArr != null) {
                    r0 = bArr[r0];
                }
                paint.setColor(r15[r0]);
                canvas.drawRect(r3, r18, r3 + clutIndex, r18 + 1, paint);
            }
            r3 += clutIndex;
        } while (!z);
        return r3;
    }

    public static C0347Fj A06(C0393Hg c0393Hg) {
        int r5 = c0393Hg.A04(16);
        c0393Hg.A08(4);
        int objectId = c0393Hg.A04(2);
        boolean zA0F = c0393Hg.A0F();
        c0393Hg.A08(1);
        byte[] bArr = null;
        byte[] bArr2 = null;
        if (objectId == 1) {
            int numberOfCodes = c0393Hg.A04(8);
            c0393Hg.A08(numberOfCodes * 16);
        } else if (objectId == 0) {
            int objectCodingMethod = c0393Hg.A04(16);
            int objectId2 = c0393Hg.A04(16);
            if (objectCodingMethod > 0) {
                bArr = new byte[objectCodingMethod];
                c0393Hg.A0E(bArr, 0, objectCodingMethod);
            }
            if (objectId2 > 0) {
                bArr2 = new byte[objectId2];
                c0393Hg.A0E(bArr2, 0, objectId2);
            } else {
                bArr2 = bArr;
            }
        }
        return new C0347Fj(r5, zA0F, bArr, bArr2);
    }

    public static C0348Fk A07(C0393Hg c0393Hg, int r11) {
        int r8 = c0393Hg.A04(8);
        int r7 = c0393Hg.A04(4);
        int r6 = c0393Hg.A04(2);
        c0393Hg.A08(2);
        int r5 = r11 - 2;
        SparseArray sparseArray = new SparseArray();
        while (r5 > 0) {
            int remainingLength = c0393Hg.A04(8);
            c0393Hg.A08(8);
            int version = c0393Hg.A04(16);
            int timeoutSecs = c0393Hg.A04(16);
            r5 -= 6;
            sparseArray.put(remainingLength, new C0349Fl(version, timeoutSecs));
        }
        return new C0348Fk(r8, r7, r6, sparseArray);
    }

    public static void A0B(C0347Fj c0347Fj, C0346Fh c0346Fh, int r11, int r12, int r13, Paint paint, Canvas canvas) {
        int[] r3;
        if (r11 == 3) {
            r3 = c0346Fh.A03;
        } else {
            if (A08[2].length() == 20) {
                throw new RuntimeException();
            }
            A08[1] = "74G7JuTvJBV0INH1XI3DUfK6d2EWZ";
            if (r11 == 2) {
                r3 = c0346Fh.A02;
            } else {
                r3 = c0346Fh.A01;
            }
        }
        A0D(c0347Fj.A03, r3, r11, r12, r13, paint, canvas);
        A0D(c0347Fj.A02, r3, r11, r12, r13 + 1, paint, canvas);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006e  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    public static void A0C(C0393Hg c0393Hg, C0352Fo c0352Fo) {
        int dataFieldLength;
        int segmentType;
        int r5 = c0393Hg.A04(8);
        int r4 = c0393Hg.A04(16);
        int pageId = c0393Hg.A04(16);
        int dataFieldLimit = c0393Hg.A02() + pageId;
        int dataFieldLength2 = pageId * 8;
        int segmentType2 = c0393Hg.A01();
        if (dataFieldLength2 > segmentType2) {
            Log.w(A09(31, 9, 63), A09(0, 31, 71));
            int segmentType3 = c0393Hg.A01();
            c0393Hg.A08(segmentType3);
            return;
        }
        switch (r5) {
            case 16:
                int segmentType4 = c0352Fo.A03;
                if (r4 == segmentType4) {
                    C0348Fk pageComposition = c0352Fo.A01;
                    C0348Fk current = A07(c0393Hg, pageId);
                    int dataFieldLength3 = A08[2].length();
                    if (dataFieldLength3 != 20) {
                        String[] strArr = A08;
                        strArr[0] = "SOWWurFjCTsQ5JKY9OnGZdezCI3KtXYI";
                        strArr[7] = "V4dNvY88haURe4qy074bHXOdfnJc7iQY";
                        int segmentType5 = current.A00;
                        if (segmentType5 != 0) {
                            c0352Fo.A01 = current;
                            c0352Fo.A08.clear();
                            c0352Fo.A06.clear();
                            c0352Fo.A07.clear();
                        } else if (pageComposition != null) {
                            dataFieldLength = pageComposition.A02;
                            segmentType = current.A02;
                            if (dataFieldLength != segmentType) {
                                c0352Fo.A01 = current;
                            }
                        }
                    } else {
                        A08[5] = "eHaCLq5ayPLh";
                        int segmentType6 = current.A00;
                        if (segmentType6 != 0) {
                            c0352Fo.A01 = current;
                            c0352Fo.A08.clear();
                            c0352Fo.A06.clear();
                            c0352Fo.A07.clear();
                        } else if (pageComposition != null) {
                            dataFieldLength = pageComposition.A02;
                            segmentType = current.A02;
                            if (dataFieldLength != segmentType) {
                                c0352Fo.A01 = current;
                            }
                        }
                    }
                }
                break;
            case 17:
                C0348Fk c0348Fk = c0352Fo.A01;
                int segmentType7 = c0352Fo.A03;
                if (r4 == segmentType7 && c0348Fk != null) {
                    C0350Fm regionComposition = A08(c0393Hg, pageId);
                    int segmentType8 = c0348Fk.A00;
                    if (segmentType8 == 0) {
                        SparseArray<C0350Fm> sparseArray = c0352Fo.A08;
                        int segmentType9 = regionComposition.A03;
                        regionComposition.A00(sparseArray.get(segmentType9));
                    }
                    SparseArray<C0350Fm> sparseArray2 = c0352Fo.A08;
                    String[] strArr2 = A08;
                    String str = strArr2[3];
                    String str2 = strArr2[4];
                    int dataFieldLength4 = str.length();
                    int segmentType10 = str2.length();
                    if (dataFieldLength4 == segmentType10) {
                        throw new RuntimeException();
                    }
                    A08[6] = "mahKYWCII7kQ";
                    int segmentType11 = regionComposition.A03;
                    sparseArray2.put(segmentType11, regionComposition);
                }
                break;
            case 18:
                int segmentType12 = c0352Fo.A03;
                if (r4 == segmentType12) {
                    C0346Fh c0346FhA04 = A04(c0393Hg, pageId);
                    SparseArray<C0346Fh> sparseArray3 = c0352Fo.A06;
                    int segmentType13 = c0346FhA04.A00;
                    sparseArray3.put(segmentType13, c0346FhA04);
                } else {
                    int segmentType14 = c0352Fo.A02;
                    if (r4 == segmentType14) {
                        C0346Fh c0346FhA05 = A04(c0393Hg, pageId);
                        SparseArray<C0346Fh> sparseArray4 = c0352Fo.A04;
                        int segmentType15 = c0346FhA05.A00;
                        sparseArray4.put(segmentType15, c0346FhA05);
                    }
                }
                break;
            case 19:
                int segmentType16 = c0352Fo.A03;
                if (r4 == segmentType16) {
                    C0347Fj c0347FjA06 = A06(c0393Hg);
                    SparseArray<C0347Fj> sparseArray5 = c0352Fo.A07;
                    int segmentType17 = c0347FjA06.A00;
                    sparseArray5.put(segmentType17, c0347FjA06);
                } else {
                    int segmentType18 = c0352Fo.A02;
                    if (r4 == segmentType18) {
                        C0347Fj c0347FjA07 = A06(c0393Hg);
                        SparseArray<C0347Fj> sparseArray6 = c0352Fo.A05;
                        int segmentType19 = c0347FjA07.A00;
                        sparseArray6.put(segmentType19, c0347FjA07);
                    }
                }
                break;
            case 20:
                int segmentType20 = c0352Fo.A03;
                if (r4 == segmentType20) {
                    c0352Fo.A00 = A05(c0393Hg);
                }
                break;
        }
        int segmentType21 = c0393Hg.A02();
        c0393Hg.A09(dataFieldLimit - segmentType21);
    }

    public static void A0D(byte[] bArr, int[] r15, int r16, int r17, int r18, Paint paint, Canvas canvas) {
        byte[] clutMapTable4To8;
        byte[] clutMapTable4To9;
        int line = r18;
        C0393Hg c0393Hg = new C0393Hg(bArr);
        byte[] clutMapTable2To8 = null;
        byte[] clutMapTable2To4 = null;
        int column = r17;
        while (c0393Hg.A01() != 0) {
            switch (c0393Hg.A04(8)) {
                case 16:
                    if (r16 == 3) {
                        clutMapTable4To9 = clutMapTable2To4 == null ? A0A : clutMapTable2To4;
                    } else if (r16 == 2) {
                        clutMapTable4To9 = clutMapTable2To8 == null ? A09 : clutMapTable2To8;
                    } else {
                        clutMapTable4To9 = null;
                        if (A08[5].length() == 5) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A08;
                        strArr[0] = "aCQdDxqS2bkmSWw219FL9FrVQLNlGxjh";
                        strArr[7] = "CXVqOrR1KNECyNPiemwICdwFVxmD3XsB";
                    }
                    if (A08[5].length() == 5) {
                        throw new RuntimeException();
                    }
                    A08[1] = "sxwfPuAvCy0meNXm9qprXKFgJpDmZ";
                    column = A01(c0393Hg, r15, clutMapTable4To9, column, line, paint, canvas);
                    c0393Hg.A05();
                    break;
                    break;
                case 17:
                    if (r16 == 3) {
                        clutMapTable4To8 = 0 == 0 ? A0B : null;
                    } else {
                        clutMapTable4To8 = null;
                    }
                    column = A02(c0393Hg, r15, clutMapTable4To8, column, line, paint, canvas);
                    c0393Hg.A05();
                    break;
                case 18:
                    column = A03(c0393Hg, r15, null, column, line, paint, canvas);
                    break;
                case 32:
                    clutMapTable2To8 = A0E(4, 4, c0393Hg);
                    break;
                case 33:
                    clutMapTable2To4 = A0E(4, 8, c0393Hg);
                    break;
                case 34:
                    clutMapTable2To4 = A0E(16, 8, c0393Hg);
                    break;
                case 240:
                    line += 2;
                    column = r17;
                    break;
            }
        }
    }

    public static byte[] A0E(int r3, int r4, C0393Hg c0393Hg) {
        byte[] bArr = new byte[r3];
        for (int i = 0; i < r3; i++) {
            bArr[i] = (byte) c0393Hg.A04(r4);
        }
        return bArr;
    }

    public static int[] A0F() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public static int[] A0G() {
        int[] r5 = new int[16];
        r5[0] = 0;
        for (int r4 = 1; r4 < r5.length; r4++) {
            if (r4 < 8) {
                int r3 = r4 & 1;
                if (A08[1].length() != 29) {
                    throw new RuntimeException();
                }
                A08[6] = "OBOqbcJ5TVgi";
                int i = r3 != 0 ? 255 : 0;
                r5[r4] = A00(255, i, (r4 & 2) != 0 ? 255 : 0, (r4 & 4) != 0 ? 255 : 0);
            } else {
                int i2 = (r4 & 1) != 0 ? 127 : 0;
                r5[r4] = A00(255, i2, (r4 & 2) != 0 ? 127 : 0, (r4 & 4) == 0 ? 0 : 127);
            }
        }
        return r5;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    public static int[] A0H() {
        int r0;
        int[] r8 = new int[256];
        r8[0] = 0;
        for (int r7 = 0; r7 < r8.length; r7++) {
            if (A08[5].length() != 5) {
                A08[5] = "yMmopDV0PROTT6iUygdI9MoWuRB";
                if (r7 < 8) {
                    int i = (r7 & 1) != 0 ? 255 : 0;
                    r8[r7] = A00(63, i, (r7 & 2) != 0 ? 255 : 0, (r7 & 4) == 0 ? 0 : 255);
                } else {
                    switch (r7 & 136) {
                        case 0:
                            int r3 = (r7 & 1) != 0 ? 85 : 0;
                            int r4 = r7 & 16;
                            if (A08[6].length() != 12) {
                                A08[6] = "5kFBsD3TZCPr";
                                if (r4 != 0) {
                                    r0 = 170;
                                } else {
                                    r0 = 0;
                                }
                            } else {
                                A08[5] = "e5fZNa";
                                if (r4 != 0) {
                                    r0 = 170;
                                } else {
                                    r0 = 0;
                                }
                            }
                            int r5 = r3 + r0;
                            int r6 = ((r7 & 2) != 0 ? 85 : 0) + ((r7 & 32) != 0 ? 170 : 0);
                            int r9 = ((r7 & 4) == 0 ? 0 : 85) + ((r7 & 64) == 0 ? 0 : 170);
                            String[] strArr = A08;
                            if (strArr[0].charAt(24) == strArr[7].charAt(24)) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A08;
                            strArr2[3] = "N";
                            strArr2[4] = "KgCT6FPPbQR5Gt38AZY6Kgkq0L3q";
                            r8[r7] = A00(255, r5, r6, r9);
                            continue;
                            break;
                        case 8:
                            int i2 = (r7 & 1) != 0 ? 85 : 0;
                            r8[r7] = A00(127, i2 + ((r7 & 16) != 0 ? 170 : 0), ((r7 & 2) != 0 ? 85 : 0) + ((r7 & 32) != 0 ? 170 : 0), ((r7 & 4) == 0 ? 0 : 85) + ((r7 & 64) == 0 ? 0 : 170));
                            continue;
                        case 128:
                            int i3 = (r7 & 1) != 0 ? 43 : 0;
                            int r10 = A00(255, i3 + 127 + ((r7 & 16) != 0 ? 85 : 0), ((r7 & 2) != 0 ? 43 : 0) + 127 + ((r7 & 32) != 0 ? 85 : 0), ((r7 & 4) == 0 ? 0 : 43) + 127 + ((r7 & 64) == 0 ? 0 : 85));
                            String[] strArr3 = A08;
                            if (strArr3[3].length() == strArr3[4].length()) {
                                throw new RuntimeException();
                            }
                            String[] strArr4 = A08;
                            strArr4[0] = "aybqBWwtY0DT9MvKUrSszXiCsWNuAoGt";
                            strArr4[7] = "n5OaccyWXsmPzT0g59BcvtkeBPKtga8v";
                            r8[r7] = r10;
                            continue;
                            break;
                        case 136:
                            int r11 = ((r7 & 1) != 0 ? 43 : 0) + ((r7 & 16) != 0 ? 85 : 0);
                            int r12 = ((r7 & 2) != 0 ? 43 : 0) + ((r7 & 32) != 0 ? 85 : 0);
                            if (A08[2].length() != 20) {
                                A08[5] = "gSUXJnsqi";
                                int r13 = (r7 & 4) == 0 ? 0 : 43;
                                int r14 = r7 & 64;
                                if (A08[2].length() != 20) {
                                    String[] strArr5 = A08;
                                    strArr5[0] = "whmrMiK0u12tANJBqhusYeSDK3rkmMFj";
                                    strArr5[7] = "x13RVeSrZB6JEJa4BQjiEaMCBMX5qcSw";
                                    r8[r7] = A00(255, r11, r12, r13 + (r14 == 0 ? 0 : 85));
                                }
                            }
                            break;
                        default:
                            continue;
                    }
                }
            }
            throw new RuntimeException();
        }
        return r8;
    }

    public final void A0J() {
        this.A06.A00();
    }
}
