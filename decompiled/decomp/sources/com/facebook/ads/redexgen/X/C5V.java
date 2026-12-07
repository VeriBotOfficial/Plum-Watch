package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.VideoStartReason;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5V implements MediaViewVideoRendererApi {
    public static byte[] A0G;
    public static String[] A0H = {"Ds1OlE9QLNwB", "aoTFD1mdY9qS2iG1b6xBMIzf9BXXSrYm", "osndMvDCAJCV1YpU", "nBivoQhUG9UhcV9idWewaYAmGQw5UcJS", "JB025Vwse6xgHKaH4PdlPsgjNbTaZijW", "Rr8Hg5ZtJOltbAd8rryGswWrdJNm13cq", "EfdUYpEvlCzoAxPYZB8PQhxNy", "DXUiKhR"};
    public static final String A0I;
    public MediaViewVideoRenderer A00;
    public VideoAutoplayBehavior A01;
    public YA A03;
    public InterfaceC0436Iz A04;
    public AF A05;
    public boolean A06;
    public boolean A07;
    public NativeAd A08;
    public final MA A0D = new E9(this);
    public final MI A0C = new E8(this);
    public final MU A0B = new E7(this);
    public final M7 A0E = new E6(this);
    public final AbstractC0559Ob A09 = new E5(this);
    public final KK A0F = new E4(this);
    public final AbstractC0545Nn A0A = new E1(this);
    public C5O A02 = new C5O();

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0G = new byte[]{-30, 7, 15, -6, 5, 2, -3, -71, -17, 2, -2, 16, -71, -4, 8, 7, 12, 13, 11, 14, -4, 13, 8, 11, -71, 9, -6, 11, -6, 6, 12, -71, 13, 18, 9, -2, -57, -34, -16, -16, -10, -12, -7, -14, -85, -8, 0, -2, -1, -85, -19, -16, -85, -5, -3, -16, -18, -16, -17, -16, -17, -85, -19, 4, -85, -20, -85, -18, -20, -9, -9, -85, -1, -6, -85, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -73, -85, -20, -7, -17, -85, -15, -6, -9, -9, -6, 2, -16, -17, -85, -19, 4, -85, -20, -85, -18, -20, -9, -9, -85, -1, -6, -85, -17, -12, -2, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -71, -27, -22, -12, -26, -17, -24, -30, -24, -26, -44, -26, -26, -20, -95, -28, -30, -19, -19, -26, -27, -95, -8, -22, -11, -23, -16, -10, -11, -95, -26, -17, -24, -30, -24, -26, -44, -26, -26, -20, -81, 74, 83, 76, 70, 76, 74, 56, 74, 74, 80, 5, 72, 70, 81, 81, 74, 73, 5, 92, 78, 89, 77, 84, 90, 89, 5, 73, 78, 88, 74, 83, 76, 70, 76, 74, 56, 74, 74, 80, 19};
    }

    static {
        A02();
        A0I = MediaViewVideoRenderer.class.getSimpleName();
    }

    public final void A03() {
        this.A00.pause(false);
        this.A05.setClientToken(null);
        this.A05.setVideoMPD(null);
        this.A05.setVideoURI((Uri) null);
        this.A05.setVideoCTA(null);
        this.A05.setNativeAd(null);
        this.A01 = VideoAutoplayBehavior.DEFAULT;
        NativeAd nativeAd = this.A08;
        if (nativeAd != null) {
            UJ.A0L(nativeAd.getInternalNativeAd()).A1c(false, false);
        }
        this.A08 = null;
        InterfaceC0436Iz interfaceC0436Iz = this.A04;
        if (interfaceC0436Iz != null) {
            interfaceC0436Iz.AG2();
        }
    }

    public final void A04(NativeAd nativeAd) {
        this.A08 = nativeAd;
        YA yaA11 = ((UJ) nativeAd.getInternalNativeAd()).A11();
        YA adObjectContext = this.A03;
        adObjectContext.A0G(yaA11);
        C5W c5w = (C5W) nativeAd.getNativeAdApi();
        this.A05.setClientToken(UJ.A0L(nativeAd.getInternalNativeAd()).A1B());
        this.A05.setVideoMPD(c5w.A01());
        this.A05.setVideoURI(c5w.A02());
        C0896ah c0896ahA0y = UJ.A0L(nativeAd.getInternalNativeAd()).A0y();
        if (c0896ahA0y != null) {
            this.A05.setVideoProgressReportIntervalMs(c0896ahA0y.A0B());
        }
        this.A05.setVideoCTA(nativeAd.getAdCallToAction());
        this.A05.setNativeAd(nativeAd);
        this.A01 = c5w.getVideoAutoplayBehavior();
        InterfaceC0436Iz interfaceC0436Iz = this.A04;
        if (interfaceC0436Iz != null) {
            interfaceC0436Iz.AFN(nativeAd);
        }
    }

    public final void A05(InterfaceC0417If interfaceC0417If) {
        this.A05.setAdEventManager(interfaceC0417If);
    }

    public final void A06(InterfaceC0436Iz interfaceC0436Iz) {
        this.A04 = interfaceC0436Iz;
    }

    public final void A07(M2 m2) {
        this.A05.setListener(m2);
    }

    public final void destroy() {
        this.A05.A0V();
    }

    public final void disengageSeek(VideoStartReason videoStartReason) {
        if (!this.A06) {
            boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
            if (A0H[6].length() != 25) {
                throw new RuntimeException();
            }
            String[] strArr = A0H;
            strArr[0] = "WtsbSHtQErqq";
            strArr[2] = "XLMSbaKAMNULMDv3";
            if (zIsDebugBuild) {
                Log.w(A0I, A01(127, 40, 5));
                return;
            }
            return;
        }
        this.A06 = false;
        if (this.A07) {
            this.A05.A0b(LR.A00(videoStartReason), 3);
        }
        this.A00.onSeekDisengaged();
    }

    public final void engageSeek() {
        if (this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(167, 40, 105));
            }
        } else {
            this.A06 = true;
            this.A07 = QY.A0A.equals(this.A05.getState());
            this.A05.A0e(false, 1);
            this.A00.onSeekEngaged();
        }
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this.A02;
    }

    public final int getCurrentTimeMs() {
        return this.A05.getCurrentPositionInMillis();
    }

    public final int getDuration() {
        return this.A05.getDuration();
    }

    public final View getVideoView() {
        return this.A05.getVideoView();
    }

    public final float getVolume() {
        return this.A05.getVolume();
    }

    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaViewVideoRenderer mediaViewVideoRenderer) {
        YA yaA02;
        this.A00 = mediaViewVideoRenderer;
        Context context = adViewConstructorParams.getContext();
        if (context instanceof YA) {
            yaA02 = (YA) context;
        } else {
            yaA02 = C5Q.A02(context);
        }
        this.A03 = yaA02;
        switch (adViewConstructorParams.getInitializationType()) {
            case 0:
                this.A05 = new AF(yaA02);
                break;
            case 1:
                this.A05 = new AF(yaA02, adViewConstructorParams.getAttributeSet());
                break;
            case 2:
                this.A05 = new AF(yaA02, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr());
                break;
            case 3:
                this.A05 = new AF(yaA02, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleRes());
                break;
            default:
                throw new IllegalArgumentException(A01(0, 37, 29));
        }
        this.A05.setEnableBackgroundVideo(mediaViewVideoRenderer.shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.A05.setLayoutParams(layoutParams);
        this.A02.addView(this.A05, -1, layoutParams);
        EnumC0482Kz.A04(this.A05, EnumC0482Kz.A0A);
        this.A05.getEventBus().A03(this.A0D, this.A0C, this.A0B, this.A0E, this.A09, this.A0F, this.A0A);
    }

    public final void pause(boolean z) {
        this.A05.A0e(z, 2);
    }

    public final void play(VideoStartReason videoStartReason) {
        this.A05.A0b(LR.A00(videoStartReason), 2);
    }

    public final void seekTo(int r5) {
        if (!this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(37, 90, 15));
                return;
            }
            return;
        }
        this.A05.A0Y(r5);
    }

    public final void setVolume(float f) {
        this.A05.setVolume(f);
    }

    public final boolean shouldAutoplay() {
        AF af = this.A05;
        if (af == null || af.getState() == QY.A06) {
            return false;
        }
        return this.A01 == VideoAutoplayBehavior.ON || this.A01 == VideoAutoplayBehavior.DEFAULT;
    }
}
