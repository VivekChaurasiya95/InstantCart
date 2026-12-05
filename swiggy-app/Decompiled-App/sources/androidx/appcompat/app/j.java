package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.v1;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends p0 implements DialogInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f267g;

    public j(ContextThemeWrapper contextThemeWrapper, int i2) {
        super(contextThemeWrapper, h(contextThemeWrapper, i2));
        this.f267g = new h(getContext(), this, getWindow());
    }

    public static int h(Context context, int i2) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.a.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final Button g(int i2) {
        h hVar = this.f267g;
        if (i2 == -3) {
            return hVar.o;
        }
        if (i2 == -2) {
            return hVar.f260l;
        }
        if (i2 == -1) {
            return hVar.f257i;
        }
        hVar.getClass();
        return null;
    }

    @Override // androidx.appcompat.app.p0, androidx.activity.t, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        h hVar = this.f267g;
        hVar.b.setContentView(hVar.z);
        Context context = hVar.f250a;
        Window window = hVar.f251c;
        View viewFindViewById2 = window.findViewById(androidx.appcompat.f.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(androidx.appcompat.f.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(androidx.appcompat.f.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(androidx.appcompat.f.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(androidx.appcompat.f.customPanel);
        View view = hVar.f255g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !h.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(androidx.appcompat.f.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (hVar.f256h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (hVar.f254f != null) {
                ((LinearLayout.LayoutParams) ((v1) viewGroup.getLayoutParams())).weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(androidx.appcompat.f.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(androidx.appcompat.f.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(androidx.appcompat.f.buttonPanel);
        ViewGroup viewGroupB = h.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = h.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = h.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(androidx.appcompat.f.scrollView);
        hVar.r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        hVar.r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        hVar.v = textView;
        if (textView != null) {
            CharSequence charSequence = hVar.f253e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                hVar.r.removeView(hVar.v);
                if (hVar.f254f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) hVar.r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(hVar.r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(hVar.f254f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        hVar.f257i = button;
        c cVar = hVar.F;
        button.setOnClickListener(cVar);
        boolean zIsEmpty = TextUtils.isEmpty(hVar.f258j);
        Button button2 = hVar.f257i;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i2 = 0;
        } else {
            button2.setText(hVar.f258j);
            hVar.f257i.setVisibility(0);
            i2 = 1;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button2);
        hVar.f260l = button3;
        button3.setOnClickListener(cVar);
        boolean zIsEmpty2 = TextUtils.isEmpty(hVar.f261m);
        Button button4 = hVar.f260l;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(hVar.f261m);
            hVar.f260l.setVisibility(0);
            i2 |= 2;
        }
        Button button5 = (Button) viewGroupB3.findViewById(R.id.button3);
        hVar.o = button5;
        button5.setOnClickListener(cVar);
        boolean zIsEmpty3 = TextUtils.isEmpty(hVar.p);
        Button button6 = hVar.o;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(hVar.p);
            hVar.o.setVisibility(0);
            i2 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.a.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i2 == 1) {
                Button button7 = hVar.f257i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i2 == 2) {
                Button button8 = hVar.f260l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i2 == 4) {
                Button button9 = hVar.o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i2 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (hVar.w != null) {
            viewGroupB.addView(hVar.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(androidx.appcompat.f.title_template).setVisibility(8);
        } else {
            hVar.t = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(hVar.f252d) || !hVar.D) {
                window.findViewById(androidx.appcompat.f.title_template).setVisibility(8);
                hVar.t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(androidx.appcompat.f.alertTitle);
                hVar.u = textView2;
                textView2.setText(hVar.f252d);
                Drawable drawable = hVar.s;
                if (drawable != null) {
                    hVar.t.setImageDrawable(drawable);
                } else {
                    hVar.u.setPadding(hVar.t.getPaddingLeft(), hVar.t.getPaddingTop(), hVar.t.getPaddingRight(), hVar.t.getPaddingBottom());
                    hVar.t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i3 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(androidx.appcompat.f.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i3 != 0) {
            NestedScrollView nestedScrollView2 = hVar.r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (hVar.f253e == null && hVar.f254f == null) ? null : viewGroupB.findViewById(androidx.appcompat.f.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(androidx.appcompat.f.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = hVar.f254f;
        if (alertController$RecycleListView != null && (!z3 || i3 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i3 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f225a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.b);
        }
        if (!z2) {
            View view2 = hVar.f254f;
            if (view2 == null) {
                view2 = hVar.r;
            }
            if (view2 != null) {
                int i4 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(androidx.appcompat.f.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(androidx.appcompat.f.scrollIndicatorDown);
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                androidx.core.view.p0.b(view2, i3 | i4, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = hVar.f254f;
        if (alertController$RecycleListView2 == null || (listAdapter = hVar.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i5 = hVar.y;
        if (i5 > -1) {
            alertController$RecycleListView2.setItemChecked(i5, true);
            alertController$RecycleListView2.setSelection(i5);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f267g.r;
        if (nestedScrollView == null || !nestedScrollView.g(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f267g.r;
        if (nestedScrollView == null || !nestedScrollView.g(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.app.p0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        h hVar = this.f267g;
        hVar.f252d = charSequence;
        TextView textView = hVar.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
