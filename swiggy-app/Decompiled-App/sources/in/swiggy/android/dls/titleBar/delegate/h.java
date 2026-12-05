package in.swiggy.android.dls.titleBar.delegate;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.work.impl.model.p;
import defpackage.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.state.i;
import in.swiggy.android.dls.titleBar.state.j;
import in.swiggy.android.dls.titleBar.state.r;
import in.swiggy.android.dls.titleBar.state.s;
import kotlin.Result;
import kotlin.jvm.internal.m;
import kotlin.k;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTextView f45294a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f45295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ThemeType f45296d;

    public h(DlsTextView dlsTextView, DlsTextView dlsTextView2, c cVar) {
        cVar.getClass();
        this.f45294a = dlsTextView;
        this.b = dlsTextView2;
        this.f45295c = cVar;
        this.f45296d = ThemeType.LIGHT;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    public final void a(DlsTextView dlsTextView, r rVar) {
        Object failure;
        Drawable drawable;
        boolean z = rVar != null && rVar.f45315f;
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(dlsTextView, z);
        dlsTextView.C(this.f45296d);
        if (!z) {
            dlsTextView.setAlpha(1.0f);
            return;
        }
        dlsTextView.setAlpha(kotlin.ranges.r.c(rVar.f45316g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
        j jVar = rVar.f45317h;
        String str = rVar.f45311a;
        CharSequence spannableString = str;
        if (jVar != null) {
            try {
                k kVar = Result.b;
                c cVar = this.f45295c;
                Context context = cVar.f45284a;
                jVar.getClass();
                i iVar = jVar.f45302a;
                if (iVar != null) {
                    Drawable drawableQ = com.bumptech.glide.e.q(context, iVar.f45301a.getResId());
                    failure = drawableQ;
                    if (drawableQ != null) {
                        if (iVar != null) {
                            drawableQ.mutate().setTint(m.R(iVar.b.getColorAttr(), context, cVar.f45288f));
                            failure = drawableQ;
                        }
                    }
                    drawable = (Drawable) (failure instanceof Result.Failure ? null : failure);
                    if (drawable == null) {
                        spannableString = new SpannableString(str);
                    } else {
                        SpannableString spannableString2 = new SpannableString(w.k("  ", str));
                        int textSize = (int) dlsTextView.getTextSize();
                        drawable.setBounds(0, 0, textSize, textSize);
                        spannableString2.setSpan(new ImageSpan(drawable, 1), 0, 1, 33);
                        spannableString = spannableString2;
                    }
                } else {
                    p.j();
                }
                failure = null;
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            drawable = (Drawable) (failure instanceof Result.Failure ? null : failure);
            if (drawable == null) {
                spannableString = new SpannableString(str);
            } else {
                SpannableString spannableString3 = new SpannableString(w.k("  ", str));
                int textSize2 = (int) dlsTextView.getTextSize();
                drawable.setBounds(0, 0, textSize2, textSize2);
                spannableString3.setSpan(new ImageSpan(drawable, 1), 0, 1, 33);
                spannableString = spannableString3;
            }
        }
        dlsTextView.setText(spannableString);
        dlsTextView.setMaxLines(rVar.f45313d);
        dlsTextView.setEllipsize(rVar.f45314e);
        s sVar = rVar.b;
        if (!(sVar instanceof s)) {
            p.j();
            return;
        }
        dlsTextView.setTextStyleV2(sVar.f45319a);
        dlsTextView.setTextColor(rVar.f45312c);
        int i2 = g.f45293a[rVar.f45318i.ordinal()];
        int i3 = 2;
        if (i2 != 1) {
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    p.j();
                    return;
                }
            } else {
                i3 = 4;
            }
        }
        dlsTextView.setTextAlignment(i3);
    }
}
