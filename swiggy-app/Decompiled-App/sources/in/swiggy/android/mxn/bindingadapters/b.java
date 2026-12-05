package in.swiggy.android.mxn.bindingadapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.ImageSpan;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f58293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f58294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f58295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f58296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f58297h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i2, int i3, h1 h1Var, Context context, int i4, int i5) {
        super(i2, i3);
        this.f58293d = 2;
        this.f58296g = h1Var;
        this.f58297h = context;
        this.f58294e = i4;
        this.f58295f = i5;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        switch (this.f58293d) {
            case 0:
            case 1:
                break;
            default:
                h1 h1Var = (h1) this.f58296g;
                Drawable drawable2 = ((Context) this.f58297h).getDrawable(this.f58294e);
                h1Var.setValue(drawable2 != null ? com.facebook.appevents.iap.t.S(drawable2, 0, 0, 7) : null);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        int i2;
        int i3 = this.f58293d;
        Object obj2 = this.f58297h;
        int i4 = this.f58295f;
        int i5 = this.f58294e;
        Object obj3 = this.f58296g;
        switch (i3) {
            case 0:
                Drawable drawable = (Drawable) obj;
                DlsTextView dlsTextView = (DlsTextView) obj2;
                drawable.setBounds(0, 0, i5, i4);
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                eVar.i((String) obj3);
                i2 = Build.VERSION.SDK_INT < 29 ? 1 : 2;
                eVar.i(" ");
                com.payu.otpparser.d.O(eVar, new ImageSpan(drawable, i2), null, 6);
                Context context = dlsTextView.getContext();
                context.getClass();
                dlsTextView.setText(eVar.a(context));
                break;
            case 1:
                Drawable drawable2 = (Drawable) obj;
                drawable2.setBounds(0, 0, i5, i4);
                in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
                eVar2.i((String) obj3);
                DlsTextView dlsTextView2 = (DlsTextView) obj2;
                i2 = Build.VERSION.SDK_INT < 29 ? 1 : 2;
                eVar2.i(" ");
                com.payu.otpparser.d.O(eVar2, new ImageSpan(drawable2, i2), null, 6);
                Context context2 = dlsTextView2.getContext();
                context2.getClass();
                dlsTextView2.setText(eVar2.a(context2));
                break;
            default:
                ((h1) obj3).setValue((Bitmap) obj);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
        switch (this.f58293d) {
            case 2:
                h1 h1Var = (h1) this.f58296g;
                Drawable drawable2 = ((Context) this.f58297h).getDrawable(this.f58295f);
                h1Var.setValue(drawable2 != null ? com.facebook.appevents.iap.t.S(drawable2, 0, 0, 7) : null);
                break;
        }
    }

    public /* synthetic */ b(int i2, int i3, String str, DlsTextView dlsTextView, int i4) {
        this.f58293d = i4;
        this.f58294e = i2;
        this.f58295f = i3;
        this.f58296g = str;
        this.f58297h = dlsTextView;
    }

    private final void i(Drawable drawable) {
    }

    private final void k(Drawable drawable) {
    }
}
