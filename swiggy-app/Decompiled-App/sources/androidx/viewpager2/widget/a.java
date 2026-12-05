package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final ViewGroup.MarginLayoutParams b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayoutManager f12290a;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public a(LinearLayoutManager linearLayoutManager) {
        this.f12290a = linearLayoutManager;
    }

    public static boolean a(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                if (a(viewGroup.getChildAt(i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1 A[LOOP:2: B:44:0x00a4->B:48:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 A[SYNTHETIC] */
    public final boolean b() {
        int iH;
        int i2;
        int top;
        int i3;
        int bottom;
        int i4;
        LinearLayoutManager linearLayoutManager = this.f12290a;
        int iH2 = linearLayoutManager.H();
        if (iH2 != 0) {
            boolean z = linearLayoutManager.p == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iH2, 2);
            for (int i5 = 0; i5 < iH2; i5++) {
                View viewG = linearLayoutManager.G(i5);
                if (viewG == null) {
                    defpackage.e.f("null view contained in the view hierarchy");
                    return false;
                }
                ViewGroup.LayoutParams layoutParams = viewG.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : b;
                int[] iArr2 = iArr[i5];
                if (z) {
                    top = viewG.getLeft();
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    top = viewG.getTop();
                    i3 = marginLayoutParams.topMargin;
                }
                iArr2[0] = top - i3;
                int[] iArr3 = iArr[i5];
                if (z) {
                    bottom = viewG.getRight();
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    bottom = viewG.getBottom();
                    i4 = marginLayoutParams.bottomMargin;
                }
                iArr3[1] = bottom + i4;
            }
            Arrays.sort(iArr, new androidx.compose.animation.graphics.vector.d(9));
            int i6 = 1;
            while (true) {
                if (i6 >= iH2) {
                    int[] iArr4 = iArr[0];
                    int i7 = iArr4[1];
                    int i8 = iArr4[0];
                    int i9 = i7 - i8;
                    if (i8 <= 0 && iArr[iH2 - 1][1] >= i9) {
                        if (linearLayoutManager.H() <= 1) {
                        }
                    }
                } else if (iArr[i6 - 1][1] == iArr[i6][0]) {
                    i6++;
                }
                iH = linearLayoutManager.H();
                for (i2 = 0; i2 < iH; i2++) {
                    if (a(linearLayoutManager.G(i2))) {
                        return true;
                    }
                }
            }
        } else if (linearLayoutManager.H() <= 1) {
            iH = linearLayoutManager.H();
            while (i2 < iH) {
                if (a(linearLayoutManager.G(i2))) {
                    return true;
                }
            }
        }
        return false;
    }
}
