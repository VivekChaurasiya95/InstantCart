package in.swiggy.android.dls.titleBar.delegate;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.b0;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.state.i;
import in.swiggy.android.dls.titleBar.state.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f45284a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f45285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f45286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ThemeType f45287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Resources.Theme f45288f;

    public c(Context context, d dVar, d dVar2, d dVar3) {
        context.getClass();
        this.f45284a = context;
        this.b = dVar;
        this.f45285c = dVar2;
        this.f45286d = dVar3;
        ThemeType themeType = ThemeType.LIGHT;
        this.f45287e = themeType;
        this.f45288f = u.k0(themeType, context);
    }

    public final void a(d dVar, j jVar) {
        View view;
        ImageView imageView;
        jVar.getClass();
        i iVar = jVar.f45302a;
        if (iVar == null) {
            p.j();
            return;
        }
        View view2 = dVar.f45289a;
        ImageView imageView2 = dVar.f45290c;
        DlsIcon dlsIcon = dVar.b;
        view2.setVisibility(0);
        view2.setClickable(true);
        view2.setFocusable(true);
        view2.setImportantForAccessibility(0);
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(dlsIcon, true);
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(imageView2, false);
        dlsIcon.d(this.f45287e);
        dlsIcon.setIcon(iVar.f45301a);
        dlsIcon.setIconTint(iVar.b);
        if (dlsIcon.getVisibility() == 0) {
            view = dlsIcon;
        } else {
            view = imageView2.getVisibility() == 0 ? imageView2 : null;
        }
        Context context = this.f45284a;
        if (view != null) {
            in.swiggy.android.widget.griddishfirst.view.di.a aVar = jVar.f45303c;
            if (Intrinsics.e(aVar, in.swiggy.android.dls.titleBar.state.f.b)) {
                view.setBackground(null);
            } else {
                if (!(aVar instanceof in.swiggy.android.dls.titleBar.state.e)) {
                    p.j();
                    return;
                }
                GradientDrawable gradientDrawableD = x0.d(1);
                gradientDrawableD.setColor(m.R(((in.swiggy.android.dls.titleBar.state.e) aVar).b.getColorAttr(), context, this.f45288f));
                view.setBackground(gradientDrawableD);
                int iK = (int) m.k(8.0f, context);
                if (view.getPaddingLeft() != iK || view.getPaddingTop() != iK || view.getPaddingRight() != iK || view.getPaddingBottom() != iK) {
                    view.setPadding(iK, iK, iK, iK);
                }
            }
        }
        in.swiggy.android.dataencryption.c cVar = new in.swiggy.android.dataencryption.c(jVar, 21);
        if (dlsIcon.getVisibility() == 0) {
            imageView = dlsIcon;
        } else {
            imageView = imageView2.getVisibility() == 0 ? imageView2 : null;
        }
        if (!Intrinsics.e(imageView, dlsIcon)) {
            imageView2 = dlsIcon;
        }
        if (imageView != null) {
            imageView.setOnClickListener(new b0(cVar, 21));
        }
        if (imageView != null) {
            imageView.setOnLongClickListener(null);
        }
        if (imageView != null) {
            String string = jVar.f45305e;
            if (string == null) {
                string = context.getString(in.swiggy.android.dls.p.title_bar_icon_button);
                string.getClass();
            }
            imageView.setContentDescription(string);
        }
        imageView2.setOnClickListener(null);
        imageView2.setOnLongClickListener(null);
        imageView2.setContentDescription(null);
    }
}
