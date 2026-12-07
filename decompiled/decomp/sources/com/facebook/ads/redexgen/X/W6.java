package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.extractor.ts.TsPayloadReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class W6 implements InterfaceC0283Co {
    public static String[] A05 = {"ZoOhGYHP8SNfCMTpI8hB8esJvCxQNk4a", "iCY0vtQk2BMTn8YKksXnllwhxYcEMWPa", "FRJmrfeKqiG8dvU06WzW6", "wyGcQq4l", "", "l2", "ODNaIWitniiqKmZchEPotBtPtmPon6SS", "r1S7VBlY5d2QYAsiLWImTDUS2fBhu4wR"};
    public final int A00;
    public final /* synthetic */ W5 A04;
    public final C0393Hg A03 = new C0393Hg(new byte[5]);
    public final SparseArray<InterfaceC0289Cv> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0283Co
    public final void A4O(C0394Hh c0394Hh) {
        C0405Ht c0405Ht;
        InterfaceC0289Cv interfaceC0289CvA4f;
        if (c0394Hh.A0E() != 2) {
            return;
        }
        if (this.A04.A05 == 1 || this.A04.A05 == 2 || this.A04.A01 == 1) {
            c0405Ht = (C0405Ht) this.A04.A0B.get(0);
        } else {
            c0405Ht = new C0405Ht(((C0405Ht) this.A04.A0B.get(0)).A03());
            this.A04.A0B.add(c0405Ht);
        }
        c0394Hh.A0Z(2);
        int r8 = c0394Hh.A0I();
        int r5 = 5;
        c0394Hh.A0Z(5);
        c0394Hh.A0a(this.A03, 2);
        int r11 = 4;
        this.A03.A08(4);
        int r2 = 12;
        c0394Hh.A0Z(this.A03.A04(12));
        int r10 = 21;
        if (this.A04.A05 == 2 && this.A04.A03 == null) {
            C0286Cs c0286Cs = new C0286Cs(21, null, null, new byte[0]);
            W5 w5 = this.A04;
            w5.A03 = w5.A09.A4f(21, c0286Cs);
            this.A04.A03.A8g(c0405Ht, this.A04.A02, new C0288Cu(r8, 21, 8192));
        }
        this.A01.clear();
        this.A02.clear();
        int r12 = c0394Hh.A04();
        while (r12 > 0) {
            c0394Hh.A0a(this.A03, r5);
            int r6 = this.A03.A04(8);
            this.A03.A08(3);
            int r3 = this.A03.A04(13);
            this.A03.A08(r11);
            int r4 = this.A03.A04(r2);
            C0286Cs c0286CsA00 = A00(c0394Hh, r4);
            if (r6 == 6) {
                r6 = c0286CsA00.A00;
            }
            r12 -= r4 + 5;
            int r7 = this.A04.A05 == 2 ? r6 : r3;
            if (!this.A04.A07.get(r7)) {
                if (this.A04.A05 == 2 && r6 == r10) {
                    W5 w6 = this.A04;
                    String[] strArr = A05;
                    if (strArr[2].length() == strArr[3].length()) {
                        throw new RuntimeException();
                    }
                    A05[0] = "McoDKrxcl9g055s4tJZatQwjzcY0TxoH";
                    interfaceC0289CvA4f = w6.A03;
                } else {
                    interfaceC0289CvA4f = this.A04.A09.A4f(r6, c0286CsA00);
                }
                if (this.A04.A05 != 2 || r3 < this.A02.get(r7, 8192)) {
                    this.A02.put(r7, r3);
                    this.A01.put(r7, interfaceC0289CvA4f);
                }
            }
            r5 = 5;
            r11 = 4;
            r2 = 12;
            r10 = 21;
        }
        int size = this.A02.size();
        for (int r9 = 0; r9 < size; r9++) {
            int r13 = this.A02.keyAt(r9);
            this.A04.A07.put(r13, true);
            InterfaceC0289Cv interfaceC0289CvValueAt = this.A01.valueAt(r9);
            if (interfaceC0289CvValueAt != null) {
                W5 w7 = this.A04;
                String[] strArr2 = A05;
                if (strArr2[5].length() == strArr2[4].length()) {
                    throw new RuntimeException();
                }
                A05[0] = "prZScD3eoAfWT6wNb9RUJeZXyBQ1ma5M";
                if (interfaceC0289CvValueAt != w7.A03) {
                    interfaceC0289CvValueAt.A8g(c0405Ht, this.A04.A02, new C0288Cu(r8, r13, 8192));
                }
                this.A04.A06.put(this.A02.valueAt(r9), interfaceC0289CvValueAt);
            }
        }
        if (this.A04.A05 == 2) {
            if (this.A04.A04) {
                return;
            }
            this.A04.A02.A5T();
            this.A04.A01 = 0;
            this.A04.A04 = true;
            return;
        }
        this.A04.A06.remove(this.A00);
        W5 w8 = this.A04;
        w8.A01 = w8.A05 != 1 ? this.A04.A01 - 1 : 0;
        if (this.A04.A01 == 0) {
            this.A04.A02.A5T();
            this.A04.A04 = true;
        }
    }

    public W6(W5 w5, int r4) {
        this.A04 = w5;
        this.A00 = r4;
    }

    private C0286Cs A00(C0394Hh c0394Hh, int r15) {
        int r8 = c0394Hh.A06();
        int r9 = r8 + r15;
        int descriptorLength = -1;
        String strTrim = null;
        List<TsPayloadReader.DvbSubtitleInfo> dvbSubtitleInfos = null;
        while (c0394Hh.A06() < r9) {
            int descriptorsStartPosition = c0394Hh.A0E();
            int r10 = c0394Hh.A06() + c0394Hh.A0E();
            if (descriptorsStartPosition == 5) {
                long jA0M = c0394Hh.A0M();
                if (jA0M != W5.A0F) {
                    long j = W5.A0G;
                    if (A05[0].charAt(13) == 108) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A05;
                    strArr[5] = "OX";
                    strArr[4] = "";
                    if (jA0M == j) {
                        descriptorLength = 135;
                    } else if (jA0M == W5.A0H) {
                        descriptorLength = 36;
                    }
                } else {
                    descriptorLength = 129;
                }
            } else if (descriptorsStartPosition == 106) {
                descriptorLength = 129;
            } else if (descriptorsStartPosition == 122) {
                descriptorLength = 135;
            } else if (descriptorsStartPosition == 123) {
                descriptorLength = 138;
            } else if (descriptorsStartPosition == 10) {
                strTrim = c0394Hh.A0S(3).trim();
            } else if (descriptorsStartPosition == 89) {
                descriptorLength = 89;
                dvbSubtitleInfos = new ArrayList<>();
                while (c0394Hh.A06() < r10) {
                    String language = c0394Hh.A0S(3).trim();
                    int streamType = c0394Hh.A0E();
                    byte[] bArr = new byte[4];
                    c0394Hh.A0c(bArr, 0, 4);
                    dvbSubtitleInfos.add(new C0285Cr(language, streamType, bArr));
                }
            }
            c0394Hh.A0Z(r10 - c0394Hh.A06());
        }
        c0394Hh.A0Y(r9);
        return new C0286Cs(descriptorLength, strTrim, dvbSubtitleInfos, Arrays.copyOfRange(c0394Hh.A00, r8, r9));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0283Co
    public final void A8g(C0405Ht c0405Ht, InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
    }
}
