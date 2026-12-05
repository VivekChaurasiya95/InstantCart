package in.swiggy.android.fragments;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.newrelic.agent.android.HttpHeaders;
import in.swiggy.android.commonapp.databinding.m6;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.mvvm.viewmodels.f0;
import in.swiggy.android.permission.PermissionRequest;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/SaveRecipientDetailsBottomDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/f0;", "Lin/swiggy/android/commonapp/databinding/m6;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SaveRecipientDetailsBottomDialogFragment extends BaseBottomSheetDialogFragment<f0, m6> {
    public final in.swiggy.android.commonapp.navigator.e Z1;
    public final in.swiggy.android.commonapp.navigator.e a2;
    public final in.swiggy.android.commonapp.navigator.e b2;
    public final in.swiggy.android.commonapp.navigator.e c2;
    public kotlin.jvm.functions.c d2;
    public in.swiggy.android.commons.utils.a e2;
    public in.swiggy.android.commoninterfaces.d f2;
    public final io.reactivex.disposables.a g2;
    public final in.swiggy.android.permission.e h2;
    public static final /* synthetic */ k[] j2 = {new MutablePropertyReference1Impl(SaveRecipientDetailsBottomDialogFragment.class, "address", "getAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, SaveRecipientDetailsBottomDialogFragment.class, HttpHeaders.OPERATION_TYPE, "getOperationType()Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", 0), new MutablePropertyReference1Impl(SaveRecipientDetailsBottomDialogFragment.class, "source", "getSource()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(SaveRecipientDetailsBottomDialogFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    public static final in.swiggy.android.commonapp.navigator.a i2 = new in.swiggy.android.commonapp.navigator.a(19);

    public SaveRecipientDetailsBottomDialogFragment() {
        super(in.swiggy.android.commonapp.i.save_recipient_details_btm_dg_fragment, q.a(f0.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.b2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.c2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.g2 = new io.reactivex.disposables.a();
        this.h2 = new in.swiggy.android.permission.e(this, z.c("android.permission.READ_CONTACTS"));
    }

    public static void L1(SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment, String str, String str2, String str3, Function0 function0, String str4, Function0 function1) {
        try {
            in.swiggy.android.commons.utils.a aVar = saveRecipientDetailsBottomDialogFragment.e2;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(2, str, str2, str3, str4, null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), (BusinessLine) saveRecipientDetailsBottomDialogFragment.c2.getValue(saveRecipientDetailsBottomDialogFragment, j2[3]));
            customDialogU.z1(new in.swiggy.android.widget.compact.item.v2.compose.factory.j(19, function0, function1));
            customDialogU.y1(new in.swiggy.android.food.pmm.g(10));
            customDialogU.x1(new in.swiggy.android.food.pmm.g(11));
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, saveRecipientDetailsBottomDialogFragment.getParentFragmentManager(), "SettingDgTag", false);
        } catch (Exception e2) {
            w.l("SettingDgTag", e2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (i3 == 150 && i4 == -1) {
            Pair pairR = in.swiggy.android.commons.utils.c.R(getActivity(), intent);
            ((f0) E1()).Y3((String) pairR.f87263a, in.swiggy.android.commons.utils.c.Z((String) pairR.b));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kotlin.jvm.functions.c cVar = this.d2;
        if (cVar != null) {
            ((f0) E1()).W3(cVar);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        BusinessLine businessLine = (BusinessLine) this.c2.getValue(this, j2[3]);
        in.swiggy.android.commons.utils.a aVar = this.e2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.e(4, ((in.swiggy.android.dependencyconfig.d) aVar).a(), businessLine)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.g2.dispose();
        super.onDestroy();
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.functions.c cVar;
        dialogInterface.getClass();
        if (Intrinsics.e(((f0) E1()).T3().getValue(), Boolean.FALSE) && (cVar = this.d2) != null) {
            k[] kVarArr = j2;
            cVar.invoke((Address) this.Z1.getValue(this, kVarArr[0]), (OperationType) this.a2.getValue(this, kVarArr[1]), 0);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        final int i3 = 0;
        ((f0) E1()).U3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(25, new Function1(this) { // from class: in.swiggy.android.fragments.e
            public final /* synthetic */ SaveRecipientDetailsBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                Resources resources;
                Resources resources2;
                String string2;
                Resources resources3;
                String string3;
                Resources resources4;
                Resources resources5;
                String string4;
                Resources resources6;
                int i4 = i3;
                final int i5 = 1;
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                        str.getClass();
                        Context f30397e = saveRecipientDetailsBottomDialogFragment.getF30397e();
                        if (f30397e != null) {
                            in.swiggy.android.orderdetails.utils.b.a0(f30397e, str, 1);
                        }
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.a aVar2 = SaveRecipientDetailsBottomDialogFragment.i2;
                        if (((Boolean) obj).booleanValue()) {
                            saveRecipientDetailsBottomDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.a aVar3 = SaveRecipientDetailsBottomDialogFragment.i2;
                        boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                        final SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment2 = this.b;
                        if (zE) {
                            saveRecipientDetailsBottomDialogFragment2.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 150);
                            ((f0) saveRecipientDetailsBottomDialogFragment2.E1()).X3("click-add-from-phonebook");
                        } else {
                            String string5 = null;
                            if (jVar instanceof in.swiggy.android.permission.h) {
                                Context f30397e2 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e2 == null || (resources6 = f30397e2.getResources()) == null || (string3 = resources6.getString(m.allow_access_to_contact_title)) == null) {
                                    string3 = "";
                                }
                                Context f30397e3 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str2 = (f30397e3 == null || (resources5 = f30397e3.getResources()) == null || (string4 = resources5.getString(m.allow_access_to_contact_permanent_denied_msg)) == null) ? "" : string4;
                                Context f30397e4 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e4 != null && (resources4 = f30397e4.getResources()) != null) {
                                    string5 = resources4.getString(in.swiggy.android.foodcommons.i.go_to_settings);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string3, str2, string5, new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i6 = i5;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i6) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(8));
                            } else if (jVar instanceof in.swiggy.android.permission.i) {
                                final int i6 = 0;
                                Function0 function0 = new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i7 = i6;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i7) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                };
                                Context f30397e5 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e5 == null || (resources3 = f30397e5.getResources()) == null || (string = resources3.getString(m.allow_access_to_contact_rationale_title)) == null) {
                                    string = "";
                                }
                                Context f30397e6 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str3 = (f30397e6 == null || (resources2 = f30397e6.getResources()) == null || (string2 = resources2.getString(m.allow_access_to_contact_rationale_msg)) == null) ? "" : string2;
                                Context f30397e7 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e7 != null && (resources = f30397e7.getResources()) != null) {
                                    string5 = resources.getString(in.swiggy.android.foodcommons.i.allow);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string, str3, string5, function0, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(9));
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.permission.e eVar = saveRecipientDetailsBottomDialogFragment.h2;
                        PermissionRequest permissionRequest = (PermissionRequest) obj;
                        in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                        int i7 = permissionRequest == null ? -1 : g.f51427a[permissionRequest.ordinal()];
                        if (i7 == 1) {
                            eVar.f62153c.f62161a.invoke();
                        } else if (i7 == 2) {
                            eVar.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i4 = 1;
        ((f0) E1()).T3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(25, new Function1(this) { // from class: in.swiggy.android.fragments.e
            public final /* synthetic */ SaveRecipientDetailsBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                Resources resources;
                Resources resources2;
                String string2;
                Resources resources3;
                String string3;
                Resources resources4;
                Resources resources5;
                String string4;
                Resources resources6;
                int i5 = i4;
                final int i6 = 1;
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                        str.getClass();
                        Context f30397e = saveRecipientDetailsBottomDialogFragment.getF30397e();
                        if (f30397e != null) {
                            in.swiggy.android.orderdetails.utils.b.a0(f30397e, str, 1);
                        }
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.a aVar2 = SaveRecipientDetailsBottomDialogFragment.i2;
                        if (((Boolean) obj).booleanValue()) {
                            saveRecipientDetailsBottomDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.a aVar3 = SaveRecipientDetailsBottomDialogFragment.i2;
                        boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                        final SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment2 = this.b;
                        if (zE) {
                            saveRecipientDetailsBottomDialogFragment2.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 150);
                            ((f0) saveRecipientDetailsBottomDialogFragment2.E1()).X3("click-add-from-phonebook");
                        } else {
                            String string5 = null;
                            if (jVar instanceof in.swiggy.android.permission.h) {
                                Context f30397e2 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e2 == null || (resources6 = f30397e2.getResources()) == null || (string3 = resources6.getString(m.allow_access_to_contact_title)) == null) {
                                    string3 = "";
                                }
                                Context f30397e3 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str2 = (f30397e3 == null || (resources5 = f30397e3.getResources()) == null || (string4 = resources5.getString(m.allow_access_to_contact_permanent_denied_msg)) == null) ? "" : string4;
                                Context f30397e4 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e4 != null && (resources4 = f30397e4.getResources()) != null) {
                                    string5 = resources4.getString(in.swiggy.android.foodcommons.i.go_to_settings);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string3, str2, string5, new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i7 = i6;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i7) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(8));
                            } else if (jVar instanceof in.swiggy.android.permission.i) {
                                final int i7 = 0;
                                Function0 function0 = new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i8 = i7;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i8) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                };
                                Context f30397e5 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e5 == null || (resources3 = f30397e5.getResources()) == null || (string = resources3.getString(m.allow_access_to_contact_rationale_title)) == null) {
                                    string = "";
                                }
                                Context f30397e6 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str3 = (f30397e6 == null || (resources2 = f30397e6.getResources()) == null || (string2 = resources2.getString(m.allow_access_to_contact_rationale_msg)) == null) ? "" : string2;
                                Context f30397e7 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e7 != null && (resources = f30397e7.getResources()) != null) {
                                    string5 = resources.getString(in.swiggy.android.foodcommons.i.allow);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string, str3, string5, function0, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(9));
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.permission.e eVar = saveRecipientDetailsBottomDialogFragment.h2;
                        PermissionRequest permissionRequest = (PermissionRequest) obj;
                        in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                        int i8 = permissionRequest == null ? -1 : g.f51427a[permissionRequest.ordinal()];
                        if (i8 == 1) {
                            eVar.f62153c.f62161a.invoke();
                        } else if (i8 == 2) {
                            eVar.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i5 = 2;
        this.h2.d().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(25, new Function1(this) { // from class: in.swiggy.android.fragments.e
            public final /* synthetic */ SaveRecipientDetailsBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                Resources resources;
                Resources resources2;
                String string2;
                Resources resources3;
                String string3;
                Resources resources4;
                Resources resources5;
                String string4;
                Resources resources6;
                int i6 = i5;
                final int i7 = 1;
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = this.b;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                        str.getClass();
                        Context f30397e = saveRecipientDetailsBottomDialogFragment.getF30397e();
                        if (f30397e != null) {
                            in.swiggy.android.orderdetails.utils.b.a0(f30397e, str, 1);
                        }
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.a aVar2 = SaveRecipientDetailsBottomDialogFragment.i2;
                        if (((Boolean) obj).booleanValue()) {
                            saveRecipientDetailsBottomDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.a aVar3 = SaveRecipientDetailsBottomDialogFragment.i2;
                        boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                        final SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment2 = this.b;
                        if (zE) {
                            saveRecipientDetailsBottomDialogFragment2.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 150);
                            ((f0) saveRecipientDetailsBottomDialogFragment2.E1()).X3("click-add-from-phonebook");
                        } else {
                            String string5 = null;
                            if (jVar instanceof in.swiggy.android.permission.h) {
                                Context f30397e2 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e2 == null || (resources6 = f30397e2.getResources()) == null || (string3 = resources6.getString(m.allow_access_to_contact_title)) == null) {
                                    string3 = "";
                                }
                                Context f30397e3 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str2 = (f30397e3 == null || (resources5 = f30397e3.getResources()) == null || (string4 = resources5.getString(m.allow_access_to_contact_permanent_denied_msg)) == null) ? "" : string4;
                                Context f30397e4 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e4 != null && (resources4 = f30397e4.getResources()) != null) {
                                    string5 = resources4.getString(in.swiggy.android.foodcommons.i.go_to_settings);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string3, str2, string5, new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i8 = i7;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i8) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(8));
                            } else if (jVar instanceof in.swiggy.android.permission.i) {
                                final int i8 = 0;
                                Function0 function0 = new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i9 = i8;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i9) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                };
                                Context f30397e5 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e5 == null || (resources3 = f30397e5.getResources()) == null || (string = resources3.getString(m.allow_access_to_contact_rationale_title)) == null) {
                                    string = "";
                                }
                                Context f30397e6 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str3 = (f30397e6 == null || (resources2 = f30397e6.getResources()) == null || (string2 = resources2.getString(m.allow_access_to_contact_rationale_msg)) == null) ? "" : string2;
                                Context f30397e7 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e7 != null && (resources = f30397e7.getResources()) != null) {
                                    string5 = resources.getString(in.swiggy.android.foodcommons.i.allow);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string, str3, string5, function0, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(9));
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.permission.e eVar = saveRecipientDetailsBottomDialogFragment.h2;
                        PermissionRequest permissionRequest = (PermissionRequest) obj;
                        in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                        int i9 = permissionRequest == null ? -1 : g.f51427a[permissionRequest.ordinal()];
                        if (i9 == 1) {
                            eVar.f62153c.f62161a.invoke();
                        } else if (i9 == 2) {
                            eVar.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i6 = 3;
        ((f0) E1()).S3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(25, new Function1(this) { // from class: in.swiggy.android.fragments.e
            public final /* synthetic */ SaveRecipientDetailsBottomDialogFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                Resources resources;
                Resources resources2;
                String string2;
                Resources resources3;
                String string3;
                Resources resources4;
                Resources resources5;
                String string4;
                Resources resources6;
                int i7 = i6;
                final int i8 = 1;
                SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment = this.b;
                switch (i7) {
                    case 0:
                        String str = (String) obj;
                        in.swiggy.android.commonapp.navigator.a aVar = SaveRecipientDetailsBottomDialogFragment.i2;
                        str.getClass();
                        Context f30397e = saveRecipientDetailsBottomDialogFragment.getF30397e();
                        if (f30397e != null) {
                            in.swiggy.android.orderdetails.utils.b.a0(f30397e, str, 1);
                        }
                        break;
                    case 1:
                        in.swiggy.android.commonapp.navigator.a aVar2 = SaveRecipientDetailsBottomDialogFragment.i2;
                        if (((Boolean) obj).booleanValue()) {
                            saveRecipientDetailsBottomDialogFragment.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        in.swiggy.android.permission.j jVar = (in.swiggy.android.permission.j) obj;
                        in.swiggy.android.commonapp.navigator.a aVar3 = SaveRecipientDetailsBottomDialogFragment.i2;
                        boolean zE = Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a);
                        final SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment2 = this.b;
                        if (zE) {
                            saveRecipientDetailsBottomDialogFragment2.startActivityForResult(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI), 150);
                            ((f0) saveRecipientDetailsBottomDialogFragment2.E1()).X3("click-add-from-phonebook");
                        } else {
                            String string5 = null;
                            if (jVar instanceof in.swiggy.android.permission.h) {
                                Context f30397e2 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e2 == null || (resources6 = f30397e2.getResources()) == null || (string3 = resources6.getString(m.allow_access_to_contact_title)) == null) {
                                    string3 = "";
                                }
                                Context f30397e3 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str2 = (f30397e3 == null || (resources5 = f30397e3.getResources()) == null || (string4 = resources5.getString(m.allow_access_to_contact_permanent_denied_msg)) == null) ? "" : string4;
                                Context f30397e4 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e4 != null && (resources4 = f30397e4.getResources()) != null) {
                                    string5 = resources4.getString(in.swiggy.android.foodcommons.i.go_to_settings);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string3, str2, string5, new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i9 = i8;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i9) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                }, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(8));
                            } else if (jVar instanceof in.swiggy.android.permission.i) {
                                final int i9 = 0;
                                Function0 function0 = new Function0() { // from class: in.swiggy.android.fragments.f
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        String packageName;
                                        Intent intent;
                                        int i10 = i9;
                                        SaveRecipientDetailsBottomDialogFragment saveRecipientDetailsBottomDialogFragment3 = saveRecipientDetailsBottomDialogFragment2;
                                        switch (i10) {
                                            case 0:
                                                in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                ((f0) saveRecipientDetailsBottomDialogFragment3.E1()).H.setValue(PermissionRequest.RATIONALE);
                                                return Unit.f87273a;
                                            default:
                                                in.swiggy.android.commonapp.navigator.a aVar5 = SaveRecipientDetailsBottomDialogFragment.i2;
                                                FragmentActivity activity = saveRecipientDetailsBottomDialogFragment3.getActivity();
                                                if (saveRecipientDetailsBottomDialogFragment3.f2 == null) {
                                                    Intrinsics.l("buildConfigDataProvider");
                                                    throw null;
                                                }
                                                if (activity != null) {
                                                    Context applicationContext = activity.getApplicationContext();
                                                    if (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) {
                                                        packageName = "in.swiggy.android";
                                                    }
                                                    try {
                                                        intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                        intent.setData(Uri.parse("package:".concat(packageName)));
                                                    } catch (ActivityNotFoundException e2) {
                                                        intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
                                                        w.l("PermissionsUtil", e2);
                                                    }
                                                    activity.startActivity(intent);
                                                    break;
                                                } else {
                                                    w.l("PermissionsUtil", new Exception("activity is null"));
                                                }
                                                return Unit.f87273a;
                                        }
                                    }
                                };
                                Context f30397e5 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e5 == null || (resources3 = f30397e5.getResources()) == null || (string = resources3.getString(m.allow_access_to_contact_rationale_title)) == null) {
                                    string = "";
                                }
                                Context f30397e6 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                String str3 = (f30397e6 == null || (resources2 = f30397e6.getResources()) == null || (string2 = resources2.getString(m.allow_access_to_contact_rationale_msg)) == null) ? "" : string2;
                                Context f30397e7 = saveRecipientDetailsBottomDialogFragment2.getF30397e();
                                if (f30397e7 != null && (resources = f30397e7.getResources()) != null) {
                                    string5 = resources.getString(in.swiggy.android.foodcommons.i.allow);
                                }
                                SaveRecipientDetailsBottomDialogFragment.L1(saveRecipientDetailsBottomDialogFragment2, string, str3, string5, function0, saveRecipientDetailsBottomDialogFragment2.getResources().getString(in.swiggy.android.foodcommons.i.cancel), new in.swiggy.android.food.pmm.g(9));
                            }
                        }
                        break;
                    default:
                        in.swiggy.android.permission.e eVar = saveRecipientDetailsBottomDialogFragment.h2;
                        PermissionRequest permissionRequest = (PermissionRequest) obj;
                        in.swiggy.android.commonapp.navigator.a aVar4 = SaveRecipientDetailsBottomDialogFragment.i2;
                        int i10 = permissionRequest == null ? -1 : g.f51427a[permissionRequest.ordinal()];
                        if (i10 == 1) {
                            eVar.f62153c.f62161a.invoke();
                        } else if (i10 == 2) {
                            eVar.f62154d.invoke();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
    }
}
