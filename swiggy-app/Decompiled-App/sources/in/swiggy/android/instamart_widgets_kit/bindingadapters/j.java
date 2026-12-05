package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.view.View;
import android.widget.TextView;
import androidx.camera.camera2.internal.f2;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54999a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f55000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f55002e;

    public /* synthetic */ j(Object obj, String str, String str2, Object obj2, int i2) {
        this.f54999a = i2;
        this.f55001d = obj;
        this.b = str;
        this.f55000c = str2;
        this.f55002e = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.f54999a;
        Object obj = this.f55002e;
        String str = this.f55000c;
        String str2 = this.b;
        Object obj2 = this.f55001d;
        switch (i10) {
            case 0:
                TextView textView = (TextView) obj2;
                textView.removeOnLayoutChangeListener(this);
                n.b(textView, str2, str, (String) obj);
                break;
            default:
                f2 f2Var = (f2) obj2;
                ((DlsTextView) f2Var.f1067a).removeOnLayoutChangeListener(this);
                f2.i0(f2Var, str2, str);
                f2.j0(f2Var, (in.swiggy.android.widget.instamart.item.component.shoppingList.b) obj, str2, str);
                break;
        }
    }
}
