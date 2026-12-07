package com.facebook.ads.redexgen.X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.analytics.AnalyticsCollector;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class XP implements C9i, DH, AR, IL, InterfaceC0325Em, GW, B8 {
    public static String[] A05 = {"3ui7943oJKQ0earBMheCpqpPzXrDt0u1", "Y87VavrouiKi9z", "P6cMiRGLac5hfjC0tRGIGRLUUUjxE7XX", "Gp12Iojej9PCs1Iei8EmhswJ2d7MPPra", "iPLJe15l61uvnh9YTjVALhylcUuC36cq", "JkCpp1uc3ZLfv8H0X3nexU5u26UQU15j", "bG94g9DZx4SnKjROolD8g6Osz0P9GRGH", "l5hRkIxgm3MuCDpPoC4K2VrrhVSesDup"};
    public InterfaceC02219n A00;
    public final HL A03;
    public final CopyOnWriteArraySet<A4> A04 = new CopyOnWriteArraySet<>();
    public final A1 A02 = new A1();
    public final C02319y A01 = new C02319y();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final A3 A04(int r16, EW ew) {
        long jA00;
        HI.A01(this.A00);
        long jA5O = this.A03.A5O();
        AbstractC02329z abstractC02329zA6Z = this.A00.A6Z();
        if (r16 != this.A00.A6a()) {
            jA00 = (r16 >= abstractC02329zA6Z.A01() || (ew != null && ew.A01())) ? 0L : abstractC02329zA6Z.A0B(r16, this.A01).A00();
        } else if (ew == null || !ew.A01()) {
            jA00 = this.A00.A6S();
        } else {
            jA00 = (this.A00.A6U() == ew.A00 && this.A00.A6V() == ew.A01) ? this.A00.A6X() : 0L;
        }
        return new A3(jA5O, abstractC02329zA6Z, r16, ew, jA00, this.A00.A6X(), this.A00.A67() - this.A00.A6S());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.GW
    public final void AAh(int r3, long j, long j2) {
        A01();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public XP(InterfaceC02219n interfaceC02219n, HL hl) {
        this.A00 = interfaceC02219n;
        this.A03 = (HL) HI.A01(hl);
    }

    private A3 A00() {
        return A05(this.A02.A03());
    }

    private A3 A01() {
        return A05(this.A02.A04());
    }

    private A3 A02() {
        return A05(this.A02.A05());
    }

    private A3 A03() {
        return A05(this.A02.A06());
    }

    private A3 A05(A2 a2) {
        if (a2 == null) {
            Object objA01 = HI.A01(this.A00);
            String[] strArr = A05;
            if (strArr[5].charAt(24) != strArr[3].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "It2FvVQ6GuD0QkNXfVFrE8OCooaDSMpJ";
            strArr2[2] = "a2HOGJm5UwCLA4g7R7QNf278R1ClTDAB";
            int r1 = ((InterfaceC02219n) objA01).A6a();
            return A04(r1, this.A02.A07(r1));
        }
        return A04(a2.A00, a2.A01);
    }

    public final void A06() {
        if (!this.A02.A0F()) {
            A3 a3A02 = A02();
            A1 a1 = this.A02;
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "qsPEDs7YPcMFbl4XVvGjNAFSUVJ30e5d";
            strArr[2] = "wNEtz3pAWSMGqURdz3XYnwNQJEjBbTAW";
            a1.A09();
            Iterator<A4> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(a3A02);
            }
        }
    }

    public final void A07() {
        List<AnalyticsCollector.WindowAndMediaPeriodId> activeMediaPeriods = new ArrayList<>(this.A02.A05);
        Iterator<AnalyticsCollector.WindowAndMediaPeriodId> it = activeMediaPeriods.iterator();
        while (it.hasNext()) {
            A2 a2 = (A2) it.next();
            AC5(a2.A00, a2.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAZ(String str, long j, long j2) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(a3A03, 1, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAa(C0252Au c0252Au) {
        A3 a3A00 = A00();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(a3A00, 1, c0252Au);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAb(C0252Au c0252Au) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(a3A02, 1, c0252Au);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAc(Format format) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(a3A03, 1, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAd(int r4) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(a3A03, r4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AAe(int r10, long j, long j2) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioUnderrun(a3A03, r10, j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void AB8(int r7, EW ew, C0324El c0324El) {
        A3 a3A04 = A04(r7, ew);
        Iterator<A4> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            A05[7] = "A4QXCUmAUOBVX64TvaZ46B5z8oAUnNZh";
            if (zHasNext) {
                it.next().onDownstreamFormatChanged(a3A04, c0324El);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B8
    public final void AB9() {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysLoaded(a3A03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B8
    public final void ABA() {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[4] = "H8nHlV26gM4XBGJAm7WOVvtwu96ZUK2X";
            strArr[2] = "PAYN32B5Yp2dRtm6BiBsWpdjvopWw5ut";
            if (zHasNext) {
                it.next().onDrmKeysRemoved(a3A03);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.B8
    public final void ABB() {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmKeysRestored(a3A03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.B8
    public final void ABC(Exception exc) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(a3A03, exc);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ABD(int r4, long j) {
        A3 a3A00 = A00();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(a3A00, r4, j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void ABo(int r3, EW ew, C0323Ek c0323Ek, C0324El c0324El) {
        A04(r3, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void ABq(int r6, EW ew, C0323Ek c0323Ek, C0324El c0324El) {
        A04(r6, ew);
        Iterator<A4> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "U0y5Da5mII5YR5LLA1Yw3vUoz2XQzjRa";
            strArr[6] = "AsACfu1w80VTJMOzwO3g8Y2nz7gc0iIE";
            if (!zHasNext) {
                return;
            } else {
                it.next();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void ABt(int r9, EW ew, C0323Ek c0323Ek, C0324El c0324El, IOException iOException, boolean z) {
        A3 a3A04 = A04(r9, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(a3A04, c0323Ek, c0324El, iOException, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void ABv(int r3, EW ew, C0323Ek c0323Ek, C0324El c0324El) {
        A04(r3, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ABx(boolean z) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadingChanged(a3A02, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void AC4(int r4, EW ew) {
        this.A02.A0B(r4, ew);
        A3 a3A04 = A04(r4, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(a3A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void AC5(int r4, EW ew) {
        this.A02.A0C(r4, ew);
        A3 a3A04 = A04(r4, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodReleased(a3A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.DH
    public final void AC8(Metadata metadata) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(a3A02, metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ACO(C02149f c02149f) {
        A3 a3A02 = A02();
        for (A4 a4 : this.A04) {
            if (A05[7].charAt(15) == 'w') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[5] = "tyr0dpEvlbVKV2bQNXg9NMaK2xy6BoSW";
            strArr[3] = "0QT1knH3BDrt7WSXrhNoOdrd2qYVbD8e";
            a4.onPlaybackParametersChanged(a3A02, c02149f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ACQ(C9K c9k) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPlayerError(a3A02, c9k);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ACS(boolean z, int r8) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[0].charAt(24) != strArr[6].charAt(24)) {
                throw new RuntimeException();
            }
            A05[1] = "LXJ0q";
            if (!zHasNext) {
                return;
            }
            A4 next = it.next();
            String[] strArr2 = A05;
            if (strArr2[4].charAt(29) != strArr2[2].charAt(29)) {
                String[] strArr3 = A05;
                strArr3[5] = "X7wD26nry5cKRUDoaHEW6GIg2BkBQsxF";
                strArr3[3] = "mBKm4QAdZAalWFRu5fZgU4pH2nbenvRU";
                next.onPlayerStateChanged(a3A02, z, r8);
            } else {
                String[] strArr4 = A05;
                strArr4[5] = "Z6EwV7KsnuzYN7ajnraaFM2k28xO4kcl";
                strArr4[3] = "L2gfOX15V0Xhx6fkmzEhPGDX2RpQhPed";
                next.onPlayerStateChanged(a3A02, z, r8);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ACU(int r4) {
        this.A02.A0A(r4);
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(a3A02, r4);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0325Em
    public final void ACe(int r4, EW ew) {
        this.A02.A0D(r4, ew);
        A3 a3A04 = A04(r4, ew);
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(a3A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ACi(Surface surface) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onRenderedFirstFrame(a3A03, surface);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ACt() {
        if (this.A02.A0F()) {
            this.A02.A08();
            A3 a3A02 = A02();
            Iterator<A4> it = this.A04.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(a3A02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void AD9(AbstractC02329z abstractC02329z, Object obj, int r6) {
        this.A02.A0E(abstractC02329z);
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(a3A02, r6);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C9i
    public final void ADC(TrackGroupArray trackGroupArray, GP gp) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(a3A02, trackGroupArray, gp);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ADK(String str, long j, long j2) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(a3A03, 2, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ADL(C0252Au c0252Au) {
        A3 a3A00 = A00();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(a3A00, 2, c0252Au);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ADM(C0252Au c0252Au) {
        A3 a3A02 = A02();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(a3A02, 2, c0252Au);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ADQ(Format format) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(a3A03, 2, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IL
    public final void ADV(int r9, int r10, int r11, float f) {
        A3 a3A03 = A03();
        Iterator<A4> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(a3A03, r9, r10, r11, f);
        }
    }
}
