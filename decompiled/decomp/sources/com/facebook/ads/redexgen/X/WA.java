package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WA implements InterfaceC0289Cv {
    public static String[] A06 = {"f3ASEvE0MACuH7PXtcW6SQzpVLuDWBs6", "UAkl7YLcJ73MhJIfOQ7gtBxP58V39hXf", "sKTt9gGYn0qCOxzPnchEZBW", "TIj2tKxLfGdHgu1Q1GnzrxOOh9OPKkUY", "NlS114awdnJt6ePSWIiXVyR", "Ttbg6FQm3oQML", "hnRFaN1D1NI4WPLkXSYbmAvKq8H9o2zk", "6DjXFLFEMVHWeegs6rtlgiLmiwpKRWRw"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC0283Co A04;
    public final C0394Hh A05 = new C0394Hh(32);

    public WA(InterfaceC0283Co interfaceC0283Co) {
        this.A04 = interfaceC0283Co;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void A4P(C0394Hh c0394Hh, boolean z) {
        int r4 = -1;
        if (z) {
            int r3 = c0394Hh.A0E();
            int r5 = c0394Hh.A06();
            String[] strArr = A06;
            String str = strArr[4];
            String str2 = strArr[2];
            int payloadStartOffset = str.length();
            if (payloadStartOffset != str2.length()) {
                throw new RuntimeException();
            }
            A06[5] = "fX8Qw0M3arh1i";
            r4 = r5 + r3;
        }
        if (this.A03) {
            if (!z) {
                return;
            }
            this.A03 = false;
            c0394Hh.A0Y(r4);
            this.A00 = 0;
        }
        while (c0394Hh.A04() > 0) {
            int payloadStartPosition = this.A00;
            if (payloadStartPosition < 3) {
                if (payloadStartPosition == 0) {
                    int tableId = c0394Hh.A0E();
                    c0394Hh.A0Y(c0394Hh.A06() - 1);
                    if (tableId == 255) {
                        this.A03 = true;
                        return;
                    }
                }
                int tableId2 = c0394Hh.A04();
                int r2 = Math.min(tableId2, 3 - this.A00);
                c0394Hh.A0c(this.A05.A00, this.A00, r2);
                int payloadStartPosition2 = this.A00 + r2;
                this.A00 = payloadStartPosition2;
                if (payloadStartPosition2 == 3) {
                    this.A05.A0W(3);
                    this.A05.A0Z(1);
                    int r6 = this.A05.A0E();
                    int headerBytesToRead = this.A05.A0E();
                    this.A02 = (r6 & 128) != 0;
                    this.A01 = (((r6 & 15) << 8) | headerBytesToRead) + 3;
                    int headerBytesToRead2 = this.A05.A05();
                    if (headerBytesToRead2 < this.A01) {
                        byte[] bArr = this.A05.A00;
                        C0394Hh c0394Hh2 = this.A05;
                        int headerBytesToRead3 = this.A01;
                        c0394Hh2.A0W(Math.min(4098, Math.max(headerBytesToRead3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.A05.A00, 0, 3);
                    }
                }
            } else {
                int r7 = c0394Hh.A04();
                int headerBytesToRead4 = this.A01;
                int r8 = Math.min(r7, headerBytesToRead4 - this.A00);
                c0394Hh.A0c(this.A05.A00, this.A00, r8);
                int payloadStartPosition3 = this.A00 + r8;
                this.A00 = payloadStartPosition3;
                int bodyBytesToRead = this.A01;
                if (payloadStartPosition3 != bodyBytesToRead) {
                    continue;
                } else {
                    if (this.A02) {
                        if (C0409Hx.A09(this.A05.A00, 0, this.A01, -1) != 0) {
                            this.A03 = true;
                            return;
                        }
                        this.A05.A0W(this.A01 - 4);
                    } else {
                        this.A05.A0W(bodyBytesToRead);
                    }
                    this.A04.A4O(this.A05);
                    this.A00 = 0;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void A8g(C0405Ht c0405Ht, InterfaceC0260Bc interfaceC0260Bc, C0288Cu c0288Cu) {
        this.A04.A8g(c0405Ht, interfaceC0260Bc, c0288Cu);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0289Cv
    public final void AEv() {
        this.A03 = true;
    }
}
