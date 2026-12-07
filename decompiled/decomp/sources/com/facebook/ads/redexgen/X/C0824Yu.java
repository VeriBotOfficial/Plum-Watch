package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0824Yu extends C5O implements AdOptionsViewApi {
    public static byte[] A03;
    public static final int A04;
    public static final int A05;
    public final ImageView A00;
    public final ImageView A01;
    public final AdOptionsView A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 125);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{91, 108, 121, 102, 123, 125, 41, 72, 109};
    }

    static {
        A02();
        A04 = (int) (C0477Ku.A02 * 23.0f);
        A05 = (int) (C0477Ku.A02 * 4.0f);
    }

    public C0824Yu(final Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView.Orientation orientation, int r11, AdOptionsView adOptionsView) {
        int r0;
        this.A02 = adOptionsView;
        final LinearLayout linearLayout = new LinearLayout(context);
        adOptionsView.addView(linearLayout);
        if (orientation == AdOptionsView.Orientation.HORIZONTAL) {
            r0 = 0;
        } else {
            r0 = 1;
        }
        linearLayout.setOrientation(r0);
        ImageView imageViewA00 = A00(EnumC0486Ld.DEFAULT_INFO_ICON);
        this.A01 = imageViewA00;
        ImageView imageViewA01 = A00(EnumC0486Ld.AD_CHOICES_ICON);
        this.A00 = imageViewA01;
        imageViewA01.setContentDescription(A01(0, 9, 116));
        linearLayout.addView(imageViewA00);
        linearLayout.addView(imageViewA01);
        setIconSizeDp(r11);
        setIconColor(-10459280);
        final UJ ujA0L = UJ.A0L(nativeAdBase.getInternalNativeAd());
        ujA0L.A1S(nativeAdLayout);
        ujA0L.A1U(this);
        C0896ah c0896ahA0y = ujA0L.A0y();
        if (c0896ahA0y != null && c0896ahA0y.A0T() && !c0896ahA0y.A0R()) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.5B
                public static String[] A04 = {"KRKQmCMMKryGk4zgpNIytFvS3TD6bAeJ", "Xc6miAmzcu08Y", "37gtSV6CsPxBYDJYgwQ03wIm04Bn1UoS", "vc4nNQQkh46pzBlyEmkoOi4CgZODKTHg", "arJKEayC0J1tSfFqlaoS22WOKdh4xl60", "Efttk19GyNCXlxxyYR0mavkkkhSaw2Qp", "IGlWio493rL8eTjetjpBhFYcUhZqKyAr", ""};

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    if (K0.A02(this)) {
                        return;
                    }
                    try {
                        ujA0L.A1I();
                        if (Build.VERSION.SDK_INT >= 16 && IP.A1z(context)) {
                            linearLayout.performAccessibilityAction(128, null);
                        }
                    } catch (Throwable th) {
                        if (A04[5].charAt(5) == 'z') {
                            throw new RuntimeException();
                        }
                        A04[6] = "upfEaDqgYzKFHRA83M0GBorRIFZJY191";
                        K0.A00(th, this);
                    }
                }
            });
            EnumC0482Kz.A04(adOptionsView, EnumC0482Kz.A0B);
        }
    }

    public C0824Yu(Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView adOptionsView) {
        this(context, nativeAdBase, nativeAdLayout, AdOptionsView.Orientation.HORIZONTAL, 23, adOptionsView);
    }

    private ImageView A00(EnumC0486Ld enumC0486Ld) {
        ImageView imageView = new ImageView(this.A02.getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int r0 = A05;
        imageView.setPadding(r0, r0, r0, r0);
        imageView.setImageBitmap(C0487Le.A01(enumC0486Ld));
        return imageView;
    }

    public final void A03(EnumC0486Ld enumC0486Ld) {
        this.A01.setImageBitmap(C0487Le.A01(enumC0486Ld));
    }

    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    public final void setIconColor(int r2) {
        this.A01.setColorFilter(r2);
        this.A00.setColorFilter(r2);
    }

    public final void setIconSizeDp(int r4) {
        int iconSize = Math.max(A04, (int) (C0477Ku.A02 * r4));
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(iconSize, iconSize);
        this.A01.setLayoutParams(iconParams);
        this.A00.setLayoutParams(iconParams);
    }

    @Override // com.facebook.ads.redexgen.X.C5O
    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = -2;
        super.setLayoutParams(layoutParams);
    }

    public final void setSingleIcon(boolean z) {
        LV.A0N(this.A01, z ? 8 : 0);
    }
}
