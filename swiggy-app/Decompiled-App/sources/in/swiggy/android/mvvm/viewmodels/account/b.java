package in.swiggy.android.mvvm.viewmodels.account;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dagger.w1;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.base.h {
    public final ObservableBoolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final in.swiggy.android.mvvm.services.a D;
    public final ObservableBoolean E;
    public final ObservableArrayList F;
    public final ObservableField G;
    public final in.swiggy.android.tejas.feature.chathead.models.a v;
    public final in.swiggy.android.mvvm.e w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public b(in.swiggy.android.tejas.feature.chathead.models.a aVar, in.swiggy.android.mvvm.services.a aVar2, in.swiggy.android.mvvm.e eVar) {
        aVar2.getClass();
        this.v = aVar;
        this.w = eVar;
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableField();
        this.A = new ObservableBoolean();
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.D = aVar2;
        this.E = new ObservableBoolean(false);
        this.F = new ObservableArrayList();
        this.G = new ObservableField();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        in.swiggy.android.tejas.feature.chathead.models.a aVar = this.v;
        in.swiggy.android.tejas.feature.chathead.models.d meta = aVar.getMeta();
        if (meta == null || (string = meta.getOrderRestaurantName()) == null) {
            string = Y3().getString(in.swiggy.android.orderdetails.i.general_issue);
        }
        this.x.f(string);
        in.swiggy.android.tejas.feature.chathead.models.d meta2 = aVar.getMeta();
        if ((meta2 != null ? meta2.getOrderType() : null) != null) {
            this.C.f(true);
            in.swiggy.android.tejas.feature.chathead.models.d meta3 = aVar.getMeta();
            this.z.f(meta3 != null ? meta3.getOrderType() : null);
        }
        in.swiggy.android.tejas.feature.chathead.models.d meta4 = aVar.getMeta();
        if ((meta4 != null ? meta4.getOrderId() : null) != null) {
            this.B.f(true);
            String string2 = Y3().getString(in.swiggy.android.commonapp.m.order_no);
            in.swiggy.android.tejas.feature.chathead.models.d meta5 = aVar.getMeta();
            this.y.f(androidx.camera.camera2.internal.l.o(string2, meta5 != null ? meta5.getOrderId() : null));
        }
        this.A.f(true);
        in.swiggy.android.tejas.feature.chathead.models.d meta6 = aVar.getMeta();
        String orderType = meta6 != null ? meta6.getOrderType() : null;
        ObservableField observableField = this.G;
        if (orderType == null) {
            observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_dark_green));
        } else {
            int iHashCode = orderType.hashCode();
            if (iHashCode != 2195582) {
                if (iHashCode != 68687948) {
                    if (iHashCode == 2033034257 && orderType.equals("Instamart")) {
                        observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_purple));
                    } else {
                        observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_dark_green));
                    }
                } else if (orderType.equals("Genie")) {
                    observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_blue));
                } else {
                    observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_dark_green));
                }
            } else if (orderType.equals("Food")) {
                observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_green));
            } else {
                observableField.f(Y3().f(in.swiggy.android.dash.g.bg_rounded_rect_dark_green));
            }
        }
        List conversations = aVar.getConversations();
        if (conversations != null) {
            ObservableArrayList observableArrayList = this.F;
            observableArrayList.clear();
            int size = conversations.size();
            for (int i2 = 0; i2 < size; i2++) {
                l lVar = new l((in.swiggy.android.tejas.feature.chathead.models.c) conversations.get(i2), this.D);
                ((w1) this.w.f57536a).Z(lVar);
                observableArrayList.add(lVar);
            }
            int size2 = observableArrayList.size();
            ObservableBoolean observableBoolean = this.E;
            if (size2 > 0) {
                observableBoolean.f(true);
            } else {
                observableBoolean.f(false);
            }
        }
    }
}
