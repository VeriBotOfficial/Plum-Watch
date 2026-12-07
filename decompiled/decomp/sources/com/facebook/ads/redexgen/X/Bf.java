package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Bf {
    public final C0394Hh A00 = new C0394Hh(10);

    public final Metadata A00(InterfaceC0259Bb interfaceC0259Bb, DQ dq) throws InterruptedException, IOException {
        int tagLength = 0;
        Metadata metadataA0O = null;
        while (true) {
            try {
                interfaceC0259Bb.ADl(this.A00.A00, 0, 10);
                this.A00.A0Y(0);
                int r1 = this.A00.A0G();
                int peekedId3Bytes = C0750Vu.A03;
                if (r1 != peekedId3Bytes) {
                    break;
                }
                this.A00.A0Z(3);
                int r3 = this.A00.A0D();
                int framesLength = r3 + 10;
                if (metadataA0O == null) {
                    byte[] bArr = new byte[framesLength];
                    System.arraycopy(this.A00.A00, 0, bArr, 0, 10);
                    interfaceC0259Bb.ADl(bArr, 10, r3);
                    metadataA0O = new C0750Vu(dq).A0O(bArr, framesLength);
                } else {
                    interfaceC0259Bb.A3S(r3);
                }
                tagLength += framesLength;
            } catch (EOFException unused) {
            }
        }
        interfaceC0259Bb.AEm();
        interfaceC0259Bb.A3S(tagLength);
        return metadataA0O;
    }
}
