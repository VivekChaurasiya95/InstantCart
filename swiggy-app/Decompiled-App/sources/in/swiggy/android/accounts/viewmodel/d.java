package in.swiggy.android.accounts.viewmodel;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29718a;
    public final /* synthetic */ m b;

    public /* synthetic */ d(m mVar, int i2) {
        this.f29718a = i2;
        this.b = mVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f29718a;
        m mVar = this.b;
        switch (i2) {
            case 3:
                mVar.n5(true);
                break;
            case 4:
                in.swiggy.android.commons.utils.w.e("m", "Error on fetching active refunds count");
                mVar.c2.f("");
                break;
            default:
                mVar.n5(true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        String string;
        ArrayList<in.swiggy.android.tejas.oldapi.models.help.i.a> arrayList;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int i2 = this.f29718a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.oldapi.network.responses.n nVar = (in.swiggy.android.tejas.oldapi.network.responses.n) obj;
                nVar.getClass();
                try {
                    int i3 = Integer.parseInt(((in.swiggy.android.tejas.oldapi.models.help.d) nVar.data).conversations.meta.total);
                    mVar.b2 = i3;
                    String str = "";
                    if (i3 == 1) {
                        string = mVar.Y3().getString(in.swiggy.android.accounts.h.one_open_thread);
                    } else if (i3 > 1) {
                        string = i3 + " " + mVar.Y3().getString(in.swiggy.android.accounts.h.open_threads);
                    } else {
                        string = "";
                    }
                    mVar.B4().y = string;
                    String string2 = mVar.a4().getString("unread_layer_conversations", "");
                    if (string2 != null) {
                        str = string2;
                    }
                    in.swiggy.android.tejas.oldapi.models.help.i iVar = (in.swiggy.android.tejas.oldapi.models.help.i) kotlin.jvm.internal.m.t().a(str, in.swiggy.android.tejas.oldapi.models.help.i.class);
                    int i4 = 0;
                    if (iVar != null && (arrayList = iVar.unReadConversations) != null) {
                        Iterator<T> it = arrayList.iterator();
                        while (it.hasNext()) {
                            i4 += ((in.swiggy.android.tejas.oldapi.models.help.i.a) it.next()).unread;
                        }
                    }
                    if (i4 == 1) {
                        mVar.Y3().getString(in.swiggy.android.accounts.h.one_unread);
                    } else if (i4 > 1) {
                        mVar.Y3().getString(in.swiggy.android.accounts.h.unread);
                    }
                    if (i4 > 0 && in.swiggy.android.network.interceptors.v.t(mVar.a4(), "flag_show_unread_message_count", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                        mVar.B4().getClass();
                    }
                    if (i3 != mVar.a2 || i4 > 0) {
                        mVar.Z1 = true;
                        mVar.t4();
                        mVar.a2 = i3;
                    }
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("m", e2);
                    return;
                }
                break;
            case 1:
                in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
                in.swiggy.android.repositories.interfaces.a aVarD4 = mVar.d4();
                dagger.a aVar2 = mVar.R;
                ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).b();
                ((in.swiggy.android.repositories.saveablecontexts.f) aVarD4).k0(aVar);
                ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).j((in.swiggy.android.tejas.oldapi.network.responses.m0) aVar.getData());
                a0 a0Var = mVar.F2;
                if (a0Var != null) {
                    in.swiggy.android.repositories.interfaces.a aVarD5 = mVar.d4();
                    Object obj2 = aVar2.get();
                    obj2.getClass();
                    boolValueOf = Boolean.valueOf(a0Var.h4(aVarD5, (in.swiggy.android.dataencryption.userdetails.g) obj2));
                } else {
                    boolValueOf = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(boolValueOf, bool)) {
                    mVar.F2 = null;
                }
                v0 v0Var = mVar.J2;
                if (Intrinsics.e(v0Var != null ? Boolean.valueOf(v0Var.h4(mVar.d4())) : null, bool)) {
                    mVar.J2 = null;
                }
                q0 q0Var = mVar.H2;
                if (Intrinsics.e(q0Var != null ? Boolean.valueOf(q0Var.h4(mVar.d4())) : null, bool)) {
                    mVar.H2 = null;
                }
                c0 c0Var = mVar.K2;
                if (Intrinsics.e(c0Var != null ? Boolean.valueOf(c0Var.h4(mVar.d4())) : null, bool)) {
                    mVar.K2 = null;
                }
                mVar.n5(true);
                break;
            case 2:
                mVar.n5(true);
                break;
            case 3:
            case 4:
            default:
                mVar.n5(true);
                break;
            case 5:
                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                in.swiggy.android.widget.list.expandable.cta.di.a.b = Long.valueOf(System.currentTimeMillis());
                in.swiggy.android.repositories.interfaces.a aVarD6 = mVar.d4();
                ((in.swiggy.android.dataencryption.userdetails.g) mVar.R.get()).b();
                ((in.swiggy.android.repositories.saveablecontexts.f) aVarD6).k0(aVar3);
                ((in.swiggy.android.dataencryption.userdetails.g) mVar.R.get()).j((in.swiggy.android.tejas.oldapi.network.responses.m0) aVar3.getData());
                a0 a0Var2 = mVar.F2;
                if (a0Var2 != null) {
                    in.swiggy.android.repositories.interfaces.a aVarD7 = mVar.d4();
                    Object obj3 = mVar.R.get();
                    obj3.getClass();
                    boolValueOf2 = Boolean.valueOf(a0Var2.h4(aVarD7, (in.swiggy.android.dataencryption.userdetails.g) obj3));
                } else {
                    boolValueOf2 = null;
                }
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(boolValueOf2, bool2)) {
                    mVar.F2 = null;
                }
                v0 v0Var2 = mVar.J2;
                if (Intrinsics.e(v0Var2 != null ? Boolean.valueOf(v0Var2.h4(mVar.d4())) : null, bool2)) {
                    mVar.J2 = null;
                }
                q0 q0Var2 = mVar.H2;
                if (Intrinsics.e(q0Var2 != null ? Boolean.valueOf(q0Var2.h4(mVar.d4())) : null, bool2)) {
                    mVar.H2 = null;
                }
                c0 c0Var2 = mVar.K2;
                if (Intrinsics.e(c0Var2 != null ? Boolean.valueOf(c0Var2.h4(mVar.d4())) : null, bool2)) {
                    mVar.K2 = null;
                }
                mVar.n5(true);
                break;
        }
    }
}
