package in.swiggy.android.dash.orderdetails.viewmodels;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.view.dialogs.SingleActionDialog;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderDetails;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40913a;
    public final /* synthetic */ t b;

    public /* synthetic */ s(t tVar, int i2) {
        this.f40913a = i2;
        this.b = tVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f40913a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                ObservableArrayList observableArrayList = tVar.f40917e;
                z zVar = tVar.u;
                a0 a0Var = tVar.r;
                List listQ0 = CollectionsKt.q0(observableArrayList, kotlin.ranges.r.k(observableArrayList.indexOf(a0Var) != -1 ? observableArrayList.indexOf(a0Var) : observableArrayList.indexOf(zVar), observableArrayList.size()));
                Iterator it = listQ0.iterator();
                while (it.hasNext()) {
                    observableArrayList.remove((in.swiggy.android.dash.c) it.next());
                }
                list.getClass();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    observableArrayList.add((in.swiggy.android.dash.c) it2.next());
                }
                Iterator it3 = listQ0.iterator();
                while (it3.hasNext()) {
                    observableArrayList.add((in.swiggy.android.dash.c) it3.next());
                }
                observableArrayList.remove(a0Var);
                observableArrayList.remove(zVar);
                break;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                in.swiggy.android.commons.utils.w.l("t", th);
                ObservableArrayList observableArrayList2 = tVar.f40917e;
                observableArrayList2.remove(tVar.p);
                z zVar2 = tVar.u;
                zVar2.f40932c.f(true);
                observableArrayList2.add(tVar.p, zVar2);
                in.swiggy.android.analytics.interfaces.a aVar = tVar.t;
                aVar.a(aVar.t("order-details", "refund-box-error", tVar.f40924l, 9999));
                break;
            case 2:
                DashOrderDetails dashOrderDetails = (DashOrderDetails) obj;
                tVar.f40919g = dashOrderDetails;
                tVar.f40918f.f(false);
                tVar.f40917e.clear();
                dashOrderDetails.getClass();
                tVar.a(dashOrderDetails);
                if (tVar.w) {
                    tVar.u.f40932c.f(false);
                    tVar.d();
                }
                break;
            default:
                if (((Throwable) obj) instanceof SwiggyExpiredTokenException) {
                    OrderDetailsFragment orderDetailsFragment = tVar.f40920h.f40836a;
                    orderDetailsFragment.getClass();
                    OrderDetailsFragment orderDetailsFragment2 = orderDetailsFragment.R;
                    Context context = orderDetailsFragment2.getF30397e();
                    if (context != null) {
                        String string = context.getString(in.swiggy.android.dash.l.login_expired);
                        string.getClass();
                        String string2 = context.getString(in.swiggy.android.dash.l.login_expired_description);
                        string2.getClass();
                        String string3 = context.getString(in.swiggy.android.dash.l.ok);
                        string3.getClass();
                        in.swiggy.android.commons.utils.z zVar3 = new in.swiggy.android.commons.utils.z(context, 2);
                        FragmentManager fragmentManager = orderDetailsFragment2.getFragmentManager();
                        DialogFragment dialogFragment = (DialogFragment) (fragmentManager != null ? fragmentManager.findFragmentByTag("SessionExpirationDialog") : null);
                        if (dialogFragment != null) {
                            FragmentManager fragmentManager2 = orderDetailsFragment2.getFragmentManager();
                            q1 q1VarBeginTransaction = fragmentManager2 != null ? fragmentManager2.beginTransaction() : null;
                            if (q1VarBeginTransaction != null) {
                                q1VarBeginTransaction.i(dialogFragment);
                            }
                        }
                        Bundle bundleG = a1.g(EntityTileTextContainer.TITLE, string, "message", string2);
                        bundleG.putString("action_text", string3);
                        SingleActionDialog singleActionDialog = new SingleActionDialog();
                        singleActionDialog.setArguments(bundleG);
                        singleActionDialog.R = zVar3;
                        FragmentManager fragmentManager3 = orderDetailsFragment2.getFragmentManager();
                        q1 q1VarBeginTransaction2 = fragmentManager3 != null ? fragmentManager3.beginTransaction() : null;
                        if (q1VarBeginTransaction2 != null) {
                            q1VarBeginTransaction2.g(0, singleActionDialog, "SessionExpirationDialog", 1);
                        }
                        if (q1VarBeginTransaction2 != null) {
                            ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                        }
                    }
                } else {
                    tVar.f40925m.f(true);
                }
                break;
        }
        return Unit.f87273a;
    }
}
