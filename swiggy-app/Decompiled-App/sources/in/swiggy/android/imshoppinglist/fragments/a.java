package in.swiggy.android.imshoppinglist.fragments;

import android.os.Bundle;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53061a;
    public final /* synthetic */ ShoppingListFragment b;

    public /* synthetic */ a(ShoppingListFragment shoppingListFragment, int i2) {
        this.f53061a = i2;
        this.b = shoppingListFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53061a;
        final ShoppingListFragment shoppingListFragment = this.b;
        Object[] objArr = 0;
        final int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.d dVar = ShoppingListFragment.C0;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(BusinessLine.Instamart, AppType.Instamart, null, 28), androidx.compose.runtime.internal.g.d(-1277743589, new a(shoppingListFragment, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                in.swiggy.android.commonapp.navigator.d dVar2 = ShoppingListFragment.C0;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarD = t.d(((in.swiggy.android.imshoppinglist.viewmodels.c) shoppingListFragment.u1()).f53367f, i0Var2, 0);
                    ArrayList arrayList = (ArrayList) shoppingListFragment.c0.getValue(shoppingListFragment, ShoppingListFragment.c1[0]);
                    boolean zI = i0Var2.i(shoppingListFragment);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.fragments.scenesOnboarding.c(shoppingListFragment, 15);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(shoppingListFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        objU2 = new Function1() { // from class: in.swiggy.android.imshoppinglist.fragments.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                ShoppingListActivity shoppingListActivity;
                                int i4 = objArr2;
                                ShoppingListFragment shoppingListFragment2 = shoppingListFragment;
                                switch (i4) {
                                    case 0:
                                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = (in.swiggy.dls.componentkit.snackbar.datamodels.g) obj3;
                                        in.swiggy.android.commonapp.navigator.d dVar3 = ShoppingListFragment.C0;
                                        gVar.getClass();
                                        FragmentActivity activity = shoppingListFragment2.getActivity();
                                        shoppingListActivity = activity instanceof ShoppingListActivity ? (ShoppingListActivity) activity : null;
                                        if (shoppingListActivity != null) {
                                            shoppingListActivity.K0(gVar);
                                        }
                                        break;
                                    default:
                                        ArrayList<String> arrayList2 = (ArrayList) obj3;
                                        in.swiggy.android.commonapp.navigator.d dVar4 = ShoppingListFragment.C0;
                                        arrayList2.getClass();
                                        FragmentActivity activity2 = shoppingListFragment2.getActivity();
                                        shoppingListActivity = activity2 instanceof ShoppingListActivity ? (ShoppingListActivity) activity2 : null;
                                        if (shoppingListActivity != null) {
                                            Bundle extras = shoppingListActivity.getIntent().getExtras();
                                            ShoppingListResultsFragment shoppingListResultsFragment = new ShoppingListResultsFragment();
                                            Bundle bundle = new Bundle();
                                            bundle.putStringArrayList("listItems", arrayList2);
                                            bundle.putAll(extras);
                                            shoppingListResultsFragment.setArguments(bundle);
                                            q1 q1VarBeginTransaction = shoppingListActivity.getSupportFragmentManager().beginTransaction();
                                            q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_in_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_out_from_left_current_activity);
                                            q1VarBeginTransaction.g(in.swiggy.android.imshoppinglist.d.shopping_list_frame, shoppingListResultsFragment, "ShoppingListResultsFragment", 1);
                                            q1VarBeginTransaction.d("ShoppingListResultsFragment");
                                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU2);
                    }
                    Function1 function1 = (Function1) objU2;
                    boolean zI3 = i0Var2.i(shoppingListFragment);
                    Object objU3 = i0Var2.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new Function1() { // from class: in.swiggy.android.imshoppinglist.fragments.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                ShoppingListActivity shoppingListActivity;
                                int i4 = i3;
                                ShoppingListFragment shoppingListFragment2 = shoppingListFragment;
                                switch (i4) {
                                    case 0:
                                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = (in.swiggy.dls.componentkit.snackbar.datamodels.g) obj3;
                                        in.swiggy.android.commonapp.navigator.d dVar3 = ShoppingListFragment.C0;
                                        gVar.getClass();
                                        FragmentActivity activity = shoppingListFragment2.getActivity();
                                        shoppingListActivity = activity instanceof ShoppingListActivity ? (ShoppingListActivity) activity : null;
                                        if (shoppingListActivity != null) {
                                            shoppingListActivity.K0(gVar);
                                        }
                                        break;
                                    default:
                                        ArrayList<String> arrayList2 = (ArrayList) obj3;
                                        in.swiggy.android.commonapp.navigator.d dVar4 = ShoppingListFragment.C0;
                                        arrayList2.getClass();
                                        FragmentActivity activity2 = shoppingListFragment2.getActivity();
                                        shoppingListActivity = activity2 instanceof ShoppingListActivity ? (ShoppingListActivity) activity2 : null;
                                        if (shoppingListActivity != null) {
                                            Bundle extras = shoppingListActivity.getIntent().getExtras();
                                            ShoppingListResultsFragment shoppingListResultsFragment = new ShoppingListResultsFragment();
                                            Bundle bundle = new Bundle();
                                            bundle.putStringArrayList("listItems", arrayList2);
                                            bundle.putAll(extras);
                                            shoppingListResultsFragment.setArguments(bundle);
                                            q1 q1VarBeginTransaction = shoppingListActivity.getSupportFragmentManager().beginTransaction();
                                            q1VarBeginTransaction.k(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_in_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_out_from_left_current_activity);
                                            q1VarBeginTransaction.g(in.swiggy.android.imshoppinglist.d.shopping_list_frame, shoppingListResultsFragment, "ShoppingListResultsFragment", 1);
                                            q1VarBeginTransaction.d("ShoppingListResultsFragment");
                                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU3);
                    }
                    in.swiggy.android.composer.feature.shoppingList.ui.b.e(new in.swiggy.android.composer.feature.shoppingList.data.c(arrayList, h1VarD, function0, function1, (Function1) objU3), shoppingListFragment, i0Var2, 8);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
