package in.swiggy.android.print;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/print/DocumentUploadStatusBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/print/e;", "Lin/swiggy/android/print/databinding/a;", "<init>", "()V", "in/swiggy/android/instamart_widgets/di/a", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DocumentUploadStatusBottomSheetFragment extends BaseBottomSheetDialogFragment<e, in.swiggy.android.print.databinding.a> {
    public static final /* synthetic */ int e2 = 0;
    public in.swiggy.android.instamart.repository.k Z1;
    public dagger.a a2;
    public in.swiggy.android.feature.print.b b2;
    public final Lazy c2;
    public String d2;

    public DocumentUploadStatusBottomSheetFragment() {
        super(t.fragment_document_upload_status, kotlin.jvm.internal.q.a(e.class));
        this.c2 = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 16));
        this.d2 = "";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final void A1() {
        ((e) E1()).T3("cross");
        ((e) E1()).T3("outside");
    }

    public final void L1() {
        FragmentActivity activity;
        FragmentActivity activity2 = getActivity();
        if (Intrinsics.e(activity2 != null ? activity2.getClass().getName() : null, PrintActivity.class.getName()) || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        ((e) E1()).T3("outside");
        L1();
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        L1();
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        int i2;
        int i3;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("arg_screen_name")) == null) {
            string = "";
        }
        this.d2 = string;
        e eVar = (e) E1();
        String str = this.d2;
        eVar.getClass();
        str.getClass();
        eVar.f62320f = str;
        Bundle arguments2 = getArguments();
        ArrayList parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("arg_document_statuses") : null;
        final int i4 = 0;
        if (parcelableArrayList != null) {
            e eVar2 = (e) E1();
            eVar2.getClass();
            eVar2.v = parcelableArrayList;
            eVar2.r = parcelableArrayList.size();
            List list = eVar2.v;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((DocumentUploadStatus) it.next()).b == DocumentUploadStatus.Status.ERROR && (i2 = i2 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            eVar2.q = i2;
            List list2 = eVar2.v;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it2 = list2.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.SUCCESS && (i3 = i3 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            eVar2.p = i3;
            eVar2.U3();
        }
        ((e) E1()).f62322h.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(5, new Function1(this) { // from class: in.swiggy.android.print.d
            public final /* synthetic */ DocumentUploadStatusBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = this.b;
                int i6 = DocumentUploadStatusBottomSheetFragment.e2;
                switch (i5) {
                    case 0:
                        documentUploadStatusBottomSheetFragment.dismiss();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("screenName", documentUploadStatusBottomSheetFragment.d2);
                        in.swiggy.android.instamart.repository.k kVar = documentUploadStatusBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        in.swiggy.android.feature.print.b bVar = documentUploadStatusBottomSheetFragment.b2;
                        if (bVar == null) {
                            Intrinsics.l("fileUploadActionsImpl");
                            throw null;
                        }
                        FragmentActivity activity = bVar.f49711a.getActivity();
                        if (activity != null) {
                            int i7 = PrintDocumentActivity.E;
                            in.swiggy.android.widget.rxcards.viewmodels.rig.h.A(activity, bundle2);
                        }
                        documentUploadStatusBottomSheetFragment.L1();
                        return Unit.f87273a;
                    default:
                        documentUploadStatusBottomSheetFragment.dismiss();
                        documentUploadStatusBottomSheetFragment.L1();
                        return Unit.f87273a;
                }
            }
        }));
        final int i5 = 1;
        ((e) E1()).n.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(5, new Function1(this) { // from class: in.swiggy.android.print.d
            public final /* synthetic */ DocumentUploadStatusBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = this.b;
                int i7 = DocumentUploadStatusBottomSheetFragment.e2;
                switch (i6) {
                    case 0:
                        documentUploadStatusBottomSheetFragment.dismiss();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("screenName", documentUploadStatusBottomSheetFragment.d2);
                        in.swiggy.android.instamart.repository.k kVar = documentUploadStatusBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        in.swiggy.android.feature.print.b bVar = documentUploadStatusBottomSheetFragment.b2;
                        if (bVar == null) {
                            Intrinsics.l("fileUploadActionsImpl");
                            throw null;
                        }
                        FragmentActivity activity = bVar.f49711a.getActivity();
                        if (activity != null) {
                            int i8 = PrintDocumentActivity.E;
                            in.swiggy.android.widget.rxcards.viewmodels.rig.h.A(activity, bundle2);
                        }
                        documentUploadStatusBottomSheetFragment.L1();
                        return Unit.f87273a;
                    default:
                        documentUploadStatusBottomSheetFragment.dismiss();
                        documentUploadStatusBottomSheetFragment.L1();
                        return Unit.f87273a;
                }
            }
        }));
        this.W = false;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        this.Y = false;
        this.X = false;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = ((in.swiggy.android.print.databinding.a) D1()).x;
        swiggyCommonRecyclerView.getClass();
        ViewGroup.LayoutParams layoutParams = swiggyCommonRecyclerView.getLayoutParams();
        androidx.constraintlayout.widget.e eVar3 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
        if (eVar3 != null) {
            eVar3.Q = ((Number) this.c2.getF87262a()).intValue();
            eVar3.O = 0;
            swiggyCommonRecyclerView.setLayoutParams(eVar3);
            swiggyCommonRecyclerView.requestLayout();
        }
    }
}
