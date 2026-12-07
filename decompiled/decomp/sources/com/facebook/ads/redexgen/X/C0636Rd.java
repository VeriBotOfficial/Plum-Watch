package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0636Rd extends FrameLayout implements PY {
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public final MediaView A04;
    public final NativeAd A05;
    public final PZ A06;
    public final ArrayList<View> A07;
    public static String[] A08 = {"LrUXeZd5oXG5wJ7", "S6ePTdxfK6c7yhvbHMQjZqIgQsLDz3QO", "YqVXoEdDoNpK3nL0El5", "Exhg7LXIw6HgSAmcccR052cOKtX3WF", "LN", "59F20xOEewuTmZzPatOKMeF6XI6ZvB1j", "IRBrDKvf2o0dBHWjf99N02m12yrR0Bg7", "KZ90h8EmVWfLUNKv0pT"};
    public static final int A0E = (int) (C0477Ku.A02 * 6.0f);
    public static final int A0D = (int) (C0477Ku.A02 * 8.0f);
    public static final int A0C = (int) (C0477Ku.A02 * 12.0f);
    public static final int A0A = (int) (C0477Ku.A02 * 350.0f);
    public static final int A09 = (int) (C0477Ku.A02 * 250.0f);
    public static final int A0B = (int) (C0477Ku.A02 * 175.0f);

    public C0636Rd(YA ya, NativeAd nativeAd, J6 j6, J7 j7, Ni ni, MediaView mediaView, AdOptionsView adOptionsView) {
        super(ya);
        ArrayList<View> arrayList = new ArrayList<>();
        this.A07 = arrayList;
        this.A05 = nativeAd;
        this.A04 = mediaView;
        PZ pz = new PZ(ya, nativeAd, j6, ni, adOptionsView);
        this.A06 = pz;
        int r1 = A0C;
        pz.setPadding(r1, r1, r1, A0E);
        addView(pz, new FrameLayout.LayoutParams(-1, -2));
        if (j7 == J7.A09 || j7 == J7.A0B) {
            A07(j6);
        }
        addView((View) mediaView, new FrameLayout.LayoutParams(-1, -2));
        if (j7 != J7.A0B || nativeAd.getAdCreativeType() != NativeAd.AdCreativeType.CAROUSEL) {
            A06(j6);
            A04(j6);
            A05(j6);
        }
        arrayList.add(ni);
        arrayList.add(mediaView);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    private int A00() {
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        TextView textView = this.A03;
        int titleHeight = 0;
        if (textView != null && textView.getVisibility() == 0) {
            measuredHeight = this.A03.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        TextView textView2 = this.A02;
        if (A08[1].charAt(0) == 'k') {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[6] = "SrhbzBCrZmwJCsE1GN19GBhRpshhKBl4";
        strArr[5] = "lZXGEU0s5y97LRskCQS4IC0Q6rEMlB8o";
        if (textView2 != null) {
            int linkDescHeight = textView2.getVisibility();
            if (linkDescHeight == 0) {
                measuredHeight2 = this.A02.getMeasuredHeight();
            } else {
                measuredHeight2 = 0;
            }
        } else {
            measuredHeight2 = 0;
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            int linkDescHeight2 = textView3.getVisibility();
            if (linkDescHeight2 == 0) {
                measuredHeight3 = this.A00.getMeasuredHeight();
            } else {
                measuredHeight3 = 0;
            }
        } else {
            measuredHeight3 = 0;
        }
        TextView textView4 = this.A01;
        if (A08[1].charAt(0) == 'k') {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[6] = "nRuc5lutSXPKh9f7kKzdW2kIhLu3nB9m";
        strArr2[5] = "FuxAmHJZMOFMUG38wB3yXnFuBZuRMBRE";
        if (textView4 != null) {
            int linkDescHeight3 = textView4.getVisibility();
            if (linkDescHeight3 == 0) {
                int titleHeight2 = this.A01.getMeasuredHeight();
                int linkDescHeight4 = A0C;
                int titleHeight3 = titleHeight2 + linkDescHeight4;
                int linkDescHeight5 = A0D;
                titleHeight = titleHeight3 + linkDescHeight5;
            }
        }
        int ctaHeight = getMeasuredHeight();
        int linkDescHeight6 = this.A06.getMeasuredHeight();
        return ((((ctaHeight - linkDescHeight6) - measuredHeight) - measuredHeight2) - measuredHeight3) - titleHeight;
    }

    private void A01() {
        TextView textView = this.A03;
        if (textView != null) {
            textView.setLines(1);
        }
        TextView textView2 = this.A02;
        if (textView2 != null) {
            textView2.setLines(1);
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            textView3.setLines(1);
        }
    }

    private void A02(int r4) {
        LV.A0N(this.A04, r4 > A0B ? 0 : 8);
        LV.A0N(this.A03, r4 > A0A ? 0 : 8);
        LV.A0N(this.A00, r4 <= A09 ? 8 : 0);
    }

    public static void A03(int r6, int r7, TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (textView != null && textView.getVisibility() == 0) {
                int r2 = LV.A04(textView, r7);
                textView.setLines(r2 + 1);
                textView.measure(r6, View.MeasureSpec.makeMeasureSpec(textView.getMeasuredHeight() + (textView.getLineHeight() * r2), 1073741824));
                r7 -= textView.getLineHeight() * r2;
            }
        }
    }

    private void A04(J6 j6) {
        if (this.A05.getAdBodyText() != null && !this.A05.getAdBodyText().trim().isEmpty()) {
            TextView textView = new TextView(getContext());
            this.A00 = textView;
            j6.A06(textView);
            this.A00.setText(this.A05.getAdBodyText());
            TextView textView2 = this.A00;
            int r1 = A0C;
            textView2.setPadding(r1, 0, r1, 0);
            addView(this.A00, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    private void A05(J6 j6) {
        if (this.A05.hasCallToAction()) {
            TextView textView = new TextView(getContext());
            this.A01 = textView;
            LV.A0K(textView);
            j6.A05(this.A01);
            this.A01.setText(this.A05.getAdCallToAction());
            TextView textView2 = this.A01;
            int r3 = A0D;
            textView2.setPadding(r3, r3, r3, r3);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(r3, 0, r3, 0);
            addView(this.A01, layoutParams);
            this.A07.add(this.A01);
        }
    }

    private void A06(J6 j6) {
        if (this.A05.getAdHeadline() != null && !this.A05.getAdHeadline().trim().isEmpty()) {
            TextView textView = new TextView(getContext());
            this.A02 = textView;
            j6.A07(textView);
            this.A02.setText(this.A05.getAdHeadline());
            TextView textView2 = this.A02;
            int r2 = A0C;
            textView2.setPadding(r2, A0D, r2, 0);
            addView(this.A02, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    private void A07(J6 j6) {
        if (this.A05.getAdLinkDescription() != null && !this.A05.getAdLinkDescription().trim().isEmpty()) {
            TextView textView = new TextView(getContext());
            this.A03 = textView;
            j6.A06(textView);
            this.A03.setText(this.A05.getAdLinkDescription());
            TextView textView2 = this.A03;
            int r2 = A0C;
            textView2.setPadding(r2, 0, r2, A0D);
            addView(this.A03, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    @Override // com.facebook.ads.redexgen.X.PY
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.PY
    public ArrayList<View> getViewsForInteraction() {
        return this.A07;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r6, int r7, int r8, int r9) {
        PZ pz = this.A06;
        int top = pz.getMeasuredHeight();
        pz.layout(r6, r7, r8, top + r7);
        int top2 = this.A06.getMeasuredHeight();
        int r10 = r7 + top2;
        TextView textView = this.A03;
        if (textView != null) {
            int top3 = textView.getVisibility();
            if (top3 == 0) {
                int measuredHeight = this.A03.getMeasuredHeight();
                int top4 = r10 + measuredHeight;
                this.A03.layout(r6, r10, r8, top4);
                r10 += measuredHeight;
            }
        }
        MediaView mediaView = this.A04;
        int top5 = mediaView.getMeasuredHeight();
        mediaView.layout(r6, r10, r8, top5 + r10);
        int top6 = this.A04.getMeasuredHeight();
        int r11 = r10 + top6;
        TextView textView2 = this.A02;
        if (textView2 != null) {
            int top7 = textView2.getMeasuredHeight();
            textView2.layout(r6, r11, r8, top7 + r11);
            int top8 = this.A02.getMeasuredHeight();
            r11 += top8;
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            int top9 = textView3.getVisibility();
            if (top9 == 0) {
                TextView textView4 = this.A00;
                if (A08[1].charAt(0) == 'k') {
                    throw new RuntimeException();
                }
                A08[3] = "gjv6mmFqHT0";
                int top10 = textView4.getMeasuredHeight();
                textView4.layout(r6, r11, r8, top10 + r11);
            }
        }
        TextView textView5 = this.A01;
        if (textView5 != null) {
            int r1 = A0C;
            int top11 = textView5.getMeasuredHeight();
            textView5.layout(r6 + r1, (r9 - top11) - r1, r8 - r1, r9 - r1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
        int emptySpace;
        A02(View.MeasureSpec.getSize(r6));
        A01();
        super.onMeasure(r5, r6);
        int requiredHeight = A00();
        int emptySpace2 = this.A04.getMediaWidth();
        if (emptySpace2 == 0) {
            emptySpace = requiredHeight;
        } else {
            int emptySpace3 = this.A04.getMediaHeight();
            if (emptySpace3 == 0 || ((C0809Ye) this.A04.getMediaViewApi()).A0N()) {
                emptySpace = requiredHeight;
            } else {
                int emptySpace4 = this.A04.getMediaHeight();
                float f = emptySpace4;
                int emptySpace5 = this.A04.getMediaWidth();
                float aspectRatio = f / emptySpace5;
                int emptySpace6 = this.A04.getMeasuredWidth();
                emptySpace = Math.min((int) (emptySpace6 * aspectRatio), requiredHeight);
            }
        }
        MediaView mediaView = this.A04;
        int mediaViewHeight = View.MeasureSpec.makeMeasureSpec(emptySpace, 1073741824);
        mediaView.measure(r5, mediaViewHeight);
        if (emptySpace < requiredHeight) {
            A03(r5, requiredHeight - emptySpace, this.A02, this.A00, this.A03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.PY
    public final void unregisterView() {
        this.A05.unregisterView();
    }
}
