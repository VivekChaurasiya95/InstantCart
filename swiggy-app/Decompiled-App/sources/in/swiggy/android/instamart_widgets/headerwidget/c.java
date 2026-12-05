package in.swiggy.android.instamart_widgets.headerwidget;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f54584d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f54585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f54586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f54587g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i2, HeaderWidgetSubtitleListView headerWidgetSubtitleListView, List list) {
        super(i2, i2);
        this.f54585e = i2;
        this.f54586f = headerWidgetSubtitleListView;
        this.f54587g = list;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        int i2 = this.f54584d;
        Object obj = this.f54587g;
        DlsTextView dlsTextView = this.f54586f;
        switch (i2) {
            case 0:
                int i3 = HeaderWidgetSubtitleListView.D;
                ((HeaderWidgetSubtitleListView) dlsTextView).D((List) obj, drawable);
                break;
            default:
                dlsTextView.setText((String) obj);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        int i2 = this.f54584d;
        Object obj2 = this.f54587g;
        DlsTextView dlsTextView = this.f54586f;
        int i3 = this.f54585e;
        switch (i2) {
            case 0:
                HeaderWidgetSubtitleListView headerWidgetSubtitleListView = (HeaderWidgetSubtitleListView) dlsTextView;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(headerWidgetSubtitleListView.getResources(), (Bitmap) obj);
                bitmapDrawable.setBounds(0, 0, i3, i3);
                headerWidgetSubtitleListView.D((List) obj2, bitmapDrawable);
                break;
            default:
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(0, 0, i3, i3);
                String str = (String) obj2;
                try {
                    SpannableString spannableString = new SpannableString("% " + str);
                    int iR = StringsKt.R(spannableString, "%", 0, false, 6);
                    int dimensionPixelSize = dlsTextView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
                    drawable.setBounds(0, -4, dimensionPixelSize, dimensionPixelSize - 4);
                    spannableString.setSpan(new in.swiggy.android.dls.textview.a(drawable, 2.0f, true), iR, iR + 1, 17);
                    dlsTextView.setText(spannableString);
                } catch (Exception unused) {
                    dlsTextView.setText(str);
                }
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
        switch (this.f54584d) {
            case 1:
                this.f54586f.setText((String) this.f54587g);
                break;
        }
    }

    public c(int i2, DlsTextView dlsTextView, String str) {
        this.f54585e = i2;
        this.f54586f = dlsTextView;
        this.f54587g = str;
    }
}
