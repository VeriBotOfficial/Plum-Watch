package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0522Mp extends ViewGroup {
    public static final int A01 = (int) (C0477Ku.A02 * 8.0f);
    public int A00;

    public C0522Mp(YA ya) {
        super(ya);
        setMotionEventSplittingEnabled(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r10, int r11, int r12, int r13) {
        int r14 = r12 - r10;
        int paddingLeft = getPaddingLeft();
        int childHeight = getPaddingTop();
        for (int childWidth = 0; childWidth < width; childWidth++) {
            View child = getChildAt(childWidth);
            int i = child.getMeasuredWidth();
            int yPos = child.getMeasuredHeight();
            int width = paddingLeft + i;
            if (width > r14) {
                paddingLeft = getPaddingLeft();
                int width2 = this.A00;
                childHeight += width2;
            }
            int xPos = paddingLeft + i;
            int width3 = childHeight + yPos;
            child.layout(paddingLeft, childHeight, xPos, width3);
            int width4 = A01;
            paddingLeft += width4 + i;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
        int size = (View.MeasureSpec.getSize(r11) - getPaddingLeft()) - getPaddingRight();
        int size2 = View.MeasureSpec.getSize(r12);
        int width = getPaddingTop();
        int r1 = size2 - width;
        int width2 = getPaddingBottom();
        int childWidth = getPaddingLeft();
        int i = 0;
        int childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(r1 - width2, Integer.MIN_VALUE);
        int width3 = getChildCount();
        int r4 = width3 > 0 ? 1 : 0;
        for (int lineHeight = 0; lineHeight < width; lineHeight++) {
            View childAt = getChildAt(lineHeight);
            int width4 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            childAt.measure(width4, childHeightMeasureSpec);
            int xPos = childAt.getMeasuredWidth();
            int width5 = childAt.getMeasuredHeight();
            int height = A01;
            i = Math.max(i, width5 + height);
            int width6 = childWidth + xPos;
            if (width6 > size) {
                r4++;
                childWidth = getPaddingLeft();
            }
            childWidth += height + xPos;
        }
        this.A00 = i;
        int width7 = A01;
        setMeasuredDimension(size, (r4 * i) + width7);
    }
}
