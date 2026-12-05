package in.swiggy.android.orderdetails.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import java.util.Arrays;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.base.h {
    public final ObservableField A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final in.swiggy.android.tejas.oldapi.models.help.m D;
    public final in.swiggy.android.orderdetails.controllerservices.impl.b E;
    public final ObservableBoolean F;
    public final ObservableInt G;
    public final int H;
    public final in.swiggy.android.tejas.oldapi.models.help.b v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableBoolean y;
    public final ObservableField z;

    public a(in.swiggy.android.tejas.oldapi.models.help.b bVar, in.swiggy.android.tejas.oldapi.models.help.m mVar, in.swiggy.android.orderdetails.controllerservices.impl.b bVar2, int i2) {
        mVar.getClass();
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableBoolean();
        this.z = new ObservableField();
        this.A = new ObservableField();
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean();
        this.F = new ObservableBoolean(false);
        this.G = new ObservableInt();
        this.v = bVar;
        this.E = bVar2;
        this.D = mVar;
        this.H = i2;
    }

    public final int h4(String str) {
        String string = a4().getString("unread_layer_conversations", "");
        in.swiggy.android.tejas.oldapi.models.help.i iVar = (in.swiggy.android.tejas.oldapi.models.help.i) kotlin.jvm.internal.m.t().a(string != null ? string : "", in.swiggy.android.tejas.oldapi.models.help.i.class);
        if ((iVar != null ? iVar.unReadConversations : null) == null) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < iVar.unReadConversations.size(); i3++) {
            if (x.q(iVar.unReadConversations.get(i3).conversationId, str, true)) {
                i2 = iVar.unReadConversations.get(i3).unread;
            }
        }
        return i2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.oldapi.models.help.b bVar = this.v;
        this.w.f(bVar.subject);
        String strM = w.m(Y3().getString(in.swiggy.android.orderdetails.i.general_issue), " | ", in.swiggy.android.apputils.x.e(Long.valueOf(bVar.createdAt)));
        String str = bVar.orderId;
        if (str != null) {
            strM = w.n("Order #", str, " | ", in.swiggy.android.apputils.x.e(Long.valueOf(bVar.createdAt)));
        }
        this.x.f(strM);
        boolean zEquals = bVar.status.equals(in.swiggy.android.tejas.oldapi.models.help.b.OPEN);
        ObservableInt observableInt = this.G;
        ObservableBoolean observableBoolean = this.y;
        if (zEquals) {
            observableBoolean.f(true);
            observableInt.f(Y3().a(in.swiggy.android.commonsui.ui.f.guavaGreen100));
        } else {
            observableBoolean.f(false);
            observableInt.f(Y3().a(in.swiggy.android.commonsui.ui.f.blackGrape30));
        }
        boolean zT = v.t(a4(), "flag_show_unread_message_count", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        boolean z = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.C;
        ObservableField observableField = this.z;
        if (z) {
            if (!zT) {
                observableField.f("Active");
                return;
            }
            int iH4 = h4(bVar.layerConversationId);
            if (iH4 == 0) {
                observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.no_new_messages));
                observableBoolean2.f(false);
                return;
            }
            if (iH4 == 1) {
                observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.one_new_message));
                observableBoolean2.f(true);
                return;
            }
            observableField.f(iH4 + " " + Y3().getString(in.swiggy.android.orderdetails.i.new_messages));
            observableBoolean2.f(true);
            return;
        }
        observableBoolean2.f(false);
        int iH5 = h4(bVar.layerConversationId);
        ObservableBoolean observableBoolean3 = this.B;
        if (iH5 == 0) {
            observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.closed_on) + " " + in.swiggy.android.apputils.x.e(Long.valueOf(bVar.updatedAt)));
            observableBoolean3.f(false);
            return;
        }
        observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.closed_on) + " " + in.swiggy.android.apputils.x.e(Long.valueOf(bVar.updatedAt)));
        ObservableField observableField2 = this.A;
        if (iH5 == 1) {
            observableBoolean3.f(true);
            observableField2.f("(" + Y3().getString(in.swiggy.android.orderdetails.i.one_unread_message) + ")");
            return;
        }
        observableBoolean3.f(true);
        observableField2.f("(" + String.format(Y3().getString(in.swiggy.android.orderdetails.i.unread_messages), Arrays.copyOf(new Object[]{Integer.valueOf(iH5)}, 1)) + ")");
    }
}
