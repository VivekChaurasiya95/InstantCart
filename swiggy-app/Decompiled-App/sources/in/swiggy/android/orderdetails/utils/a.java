package in.swiggy.android.orderdetails.utils;

import com.facebook.appevents.internal.e;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.oldapi.models.order.s;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61196a;
    public final Font b;

    public a(s sVar) {
        this.f61196a = e.Q(sVar.getFont_color(), 0);
        this.b = in.swiggy.android.widget.instamart.grid.di.a.j(sVar.getFont_type(), Font.Regular);
    }
}
