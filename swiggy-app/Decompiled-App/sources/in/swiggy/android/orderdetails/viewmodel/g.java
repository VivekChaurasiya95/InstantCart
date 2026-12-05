package in.swiggy.android.orderdetails.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.oldapi.models.order.r;
import in.swiggy.android.tejas.oldapi.models.order.t;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField f61222a;
    public final ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f61223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f61224d;

    public g(String str, t tVar, int i2) {
        String displayText;
        r meta;
        r meta2;
        String fontType = null;
        str = (i2 & 1) != 0 ? null : str;
        tVar = (i2 & 2) != 0 ? null : tVar;
        ObservableField observableField = new ObservableField();
        this.f61222a = observableField;
        ObservableField observableField2 = new ObservableField();
        this.b = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.f61223c = new ObservableBoolean(false);
        this.f61224d = new ObservableBoolean(false);
        if (str != null) {
            displayText = str;
        } else if (tVar == null || (displayText = tVar.getDisplayText()) == null) {
            displayText = "";
        }
        observableField.f(displayText);
        observableField2.f(Integer.valueOf(com.facebook.appevents.internal.e.Q((tVar == null || (meta2 = tVar.getMeta()) == null) ? null : meta2.getBackgroundColor(), in.swiggy.android.commonsui.ui.f.blackGrape0)));
        if (tVar != null && (meta = tVar.getMeta()) != null) {
            fontType = meta.getFontType();
        }
        observableField3.f(in.swiggy.android.widget.instamart.grid.di.a.j(fontType, (str == null || str.length() == 0) ? Font.Regular : Font.Medium));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f61223c.f(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.f61224d.f(true);
    }
}
