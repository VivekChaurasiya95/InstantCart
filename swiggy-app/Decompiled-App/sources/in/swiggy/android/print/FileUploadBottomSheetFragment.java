package in.swiggy.android.print;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/print/FileUploadBottomSheetFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/print/o;", "Lin/swiggy/android/print/databinding/b;", "<init>", "()V", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FileUploadBottomSheetFragment extends BaseBottomSheetDialogFragment<o, in.swiggy.android.print.databinding.b> {
    public static final /* synthetic */ int d2 = 0;
    public in.swiggy.android.instamart.repository.k Z1;
    public in.swiggy.android.feature.print.b a2;
    public in.swiggy.android.mvvm.services.k b2;
    public String c2;

    public FileUploadBottomSheetFragment() {
        super(t.fragment_file_upload_bottom_sheet, kotlin.jvm.internal.q.a(o.class));
        this.c2 = "";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final void A1() {
        ((o) E1()).X3("cross");
    }

    public final in.swiggy.android.feature.print.b L1() {
        in.swiggy.android.feature.print.b bVar = this.a2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("fileUploadActionsImpl");
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        ((o) E1()).T3();
        ((o) E1()).X3("outside");
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        FragmentActivity activity;
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        ((o) E1()).T3();
        if (!Intrinsics.e(((o) E1()).f62345m.getValue(), k.f62333a) && ((o) E1()).o.getValue() == 0 && ((o) E1()).t.getValue() == 0 && (activity = getActivity()) != null) {
            activity.finish();
        }
        if (Intrinsics.e(((o) E1()).v.getValue(), Boolean.TRUE)) {
            ((o) E1()).S.invoke();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        int i2;
        View currentFocus;
        View currentFocus2;
        Window window;
        view.getClass();
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        FragmentActivity activity = getActivity();
        final int i3 = 2;
        if (activity != null && (currentFocus2 = activity.getCurrentFocus()) != null) {
            FragmentActivity activity2 = getActivity();
            Object systemService = activity2 != null ? activity2.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus2.getWindowToken(), 2);
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (currentFocus = activity3.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
        }
        Bundle arguments = getArguments();
        ArrayList parcelableArrayList = arguments != null ? arguments.getParcelableArrayList("arg_file_infos") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("screenName")) == null) {
            string = "";
        }
        this.c2 = string;
        final int i4 = 3;
        final int i5 = 1;
        final int i6 = 0;
        if (parcelableArrayList != null) {
            o oVar = (o) E1();
            LinkedHashMap linkedHashMap = oVar.E;
            LinkedHashMap linkedHashMap2 = oVar.B;
            linkedHashMap2.clear();
            if (parcelableArrayList.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = parcelableArrayList.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((DocumentUploadStatus) it.next()).b == DocumentUploadStatus.Status.UPLOADING && (i2 = i2 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            oVar.C = i2;
            oVar.D = parcelableArrayList.size();
            linkedHashMap.clear();
            oVar.G = false;
            oVar.H = false;
            Iterator it2 = a0.h(parcelableArrayList).iterator();
            while (((kotlin.ranges.j) it2).f87490c) {
                int iNextInt = ((k0) it2).nextInt();
                linkedHashMap.put(Integer.valueOf(iNextInt), 0);
                linkedHashMap2.put(Integer.valueOf(iNextInt), parcelableArrayList.get(iNextInt));
            }
            oVar.r.setValue(CollectionsKt.E0(linkedHashMap2.values()));
            oVar.b4();
            oVar.Y3();
            if (oVar.C == 0 && !parcelableArrayList.isEmpty()) {
                oVar.G = true;
                oVar.s.setValue(parcelableArrayList);
            }
            ((o) E1()).f57508a = getArguments();
            o oVar2 = (o) E1();
            oVar2.getClass();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(oVar2), null, null, new FileUploadBottomSheetViewModel$fetchPreSigned$1(oVar2, null), 3);
        }
        in.swiggy.android.feature.print.b.d(L1(), EventType.IMPRESSION, this.c2, "impression-upload-documents", null, 24);
        ((o) E1()).q.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(6, new Function1(this) { // from class: in.swiggy.android.print.f
            public final /* synthetic */ FileUploadBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DocumentMetaInfo documentMetaInfo;
                String docId;
                String strB;
                String strA;
                int i7 = i6;
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = this.b;
                switch (i7) {
                    case 0:
                        List list = (List) obj;
                        int i8 = FileUploadBottomSheetFragment.d2;
                        list.getClass();
                        List list2 = list;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                            arrayList2.add(batchValidateDocument != null ? batchValidateDocument.g() : null);
                        }
                        Bundle bundle2 = new Bundle();
                        if (Intrinsics.e(fileUploadBottomSheetFragment.c2, "store-menu-print-customize-instamart")) {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayList2));
                        } else {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(CollectionsKt.j0(arrayList2, q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h))));
                        }
                        in.swiggy.android.instamart.repository.k kVar = fileUploadBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) CollectionsKt.firstOrNull(arrayList2);
                        if (validateDocumentResponse != null && (documentMetaInfo = validateDocumentResponse.getDocumentMetaInfo()) != null && (docId = documentMetaInfo.getDocId()) != null) {
                            bundle2.putString("docId", docId);
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (((DocumentUploadStatus) it4.next()).b == DocumentUploadStatus.Status.ERROR) {
                                    bundle2.putParcelableArrayList("extra_document_status_info", new ArrayList<>(list));
                                }
                            }
                        }
                        FragmentActivity activity4 = fileUploadBottomSheetFragment.getActivity();
                        if (activity4 != null) {
                            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "print");
                            int i9 = PrintActivity.v;
                            androidx.camera.core.impl.utils.p.M(activity4, bundle2);
                            fileUploadBottomSheetFragment.dismiss();
                            activity4.finish();
                        }
                        return Unit.f87273a;
                    case 1:
                        m mVar = (m) obj;
                        int i10 = FileUploadBottomSheetFragment.d2;
                        if (Intrinsics.e(mVar, j.f62332a)) {
                            fileUploadBottomSheetFragment.dismiss();
                        } else if (Intrinsics.e(mVar, k.f62333a)) {
                            fileUploadBottomSheetFragment.dismiss();
                            in.swiggy.android.feature.print.b bVarL1 = fileUploadBottomSheetFragment.L1();
                            in.swiggy.android.mvvm.services.k kVar2 = fileUploadBottomSheetFragment.b2;
                            if (kVar2 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            bVarL1.e("Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again", kVar2.getString(v.ok_got_it_txt), null, new in.swiggy.android.orderdetails.viewmodel.account.c(3, bVarL1, fileUploadBottomSheetFragment), null);
                            EventType eventType = EventType.IMPRESSION;
                            String str = fileUploadBottomSheetFragment.c2;
                            Pair pair = new Pair(EntityTileTextContainer.TITLE, "Sorry! File upload failed");
                            Pair pair2 = new Pair("errorType", "system error");
                            Collection collectionValues = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList3 = new ArrayList(b0.q(collectionValues, 10));
                            Iterator it5 = collectionValues.iterator();
                            while (it5.hasNext()) {
                                String str2 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it5.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str2 == null) {
                                    str2 = "";
                                }
                                arrayList3.add(str2);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL1, eventType, str, "impression-error-popup", p0.g(pair, pair2, new Pair("doc_type", q.d(arrayList3))), 8);
                        }
                        return Unit.f87273a;
                    case 2:
                        in.swiggy.android.tejas.commons.error.n nVar = (in.swiggy.android.tejas.commons.error.n) obj;
                        int i11 = FileUploadBottomSheetFragment.d2;
                        if (nVar == null || (strB = nVar.b()) == null) {
                            strB = "compliance";
                        }
                        if (nVar != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String strC = nVar.c();
                            if (strC != null && (strA = nVar.a()) != null) {
                                in.swiggy.android.feature.print.b bVarL2 = fileUploadBottomSheetFragment.L1();
                                in.swiggy.android.mvvm.services.k kVar3 = fileUploadBottomSheetFragment.b2;
                                if (kVar3 == null) {
                                    Intrinsics.l("resourcesService");
                                    throw null;
                                }
                                bVarL2.e(strC, strA, kVar3.getString(v.ok_got_it_txt), null, new in.swiggy.android.dls.compose.filterchip.dropdown.a((Object) fileUploadBottomSheetFragment, strC, (Object) strB, 16), null);
                            }
                            in.swiggy.android.feature.print.b bVarL3 = fileUploadBottomSheetFragment.L1();
                            EventType eventType2 = EventType.IMPRESSION;
                            String str3 = fileUploadBottomSheetFragment.c2;
                            Pair pair3 = new Pair("errorType", strB);
                            String strC2 = nVar.c();
                            if (strC2 == null) {
                                strC2 = "";
                            }
                            Pair pair4 = new Pair(EntityTileTextContainer.TITLE, strC2);
                            Collection collectionValues2 = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList4 = new ArrayList(b0.q(collectionValues2, 10));
                            Iterator it6 = collectionValues2.iterator();
                            while (it6.hasNext()) {
                                String str4 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it6.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList4.add(str4);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL3, eventType2, str3, "impression-error-popup", p0.g(pair3, pair4, new Pair("doc_type", q.d(arrayList4))), 8);
                        }
                        return Unit.f87273a;
                    default:
                        List list3 = (List) obj;
                        int i12 = FileUploadBottomSheetFragment.d2;
                        if (list3 != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String str5 = fileUploadBottomSheetFragment.c2;
                            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list3);
                            DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = new DocumentUploadStatusBottomSheetFragment();
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("arg_document_statuses", arrayList5);
                            if (str5 != null) {
                                bundle3.putString("arg_screen_name", str5);
                            }
                            documentUploadStatusBottomSheetFragment.setArguments(bundle3);
                            q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h);
                            in.swiggy.android.dodineoutwidgets.di.a.M(documentUploadStatusBottomSheetFragment, fileUploadBottomSheetFragment.getParentFragmentManager(), "DocumentUploadStatusBottomSheetFragment", false);
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((o) E1()).f62345m.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(6, new Function1(this) { // from class: in.swiggy.android.print.f
            public final /* synthetic */ FileUploadBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DocumentMetaInfo documentMetaInfo;
                String docId;
                String strB;
                String strA;
                int i7 = i5;
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = this.b;
                switch (i7) {
                    case 0:
                        List list = (List) obj;
                        int i8 = FileUploadBottomSheetFragment.d2;
                        list.getClass();
                        List list2 = list;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                            arrayList2.add(batchValidateDocument != null ? batchValidateDocument.g() : null);
                        }
                        Bundle bundle2 = new Bundle();
                        if (Intrinsics.e(fileUploadBottomSheetFragment.c2, "store-menu-print-customize-instamart")) {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayList2));
                        } else {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(CollectionsKt.j0(arrayList2, q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h))));
                        }
                        in.swiggy.android.instamart.repository.k kVar = fileUploadBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) CollectionsKt.firstOrNull(arrayList2);
                        if (validateDocumentResponse != null && (documentMetaInfo = validateDocumentResponse.getDocumentMetaInfo()) != null && (docId = documentMetaInfo.getDocId()) != null) {
                            bundle2.putString("docId", docId);
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (((DocumentUploadStatus) it4.next()).b == DocumentUploadStatus.Status.ERROR) {
                                    bundle2.putParcelableArrayList("extra_document_status_info", new ArrayList<>(list));
                                }
                            }
                        }
                        FragmentActivity activity4 = fileUploadBottomSheetFragment.getActivity();
                        if (activity4 != null) {
                            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "print");
                            int i9 = PrintActivity.v;
                            androidx.camera.core.impl.utils.p.M(activity4, bundle2);
                            fileUploadBottomSheetFragment.dismiss();
                            activity4.finish();
                        }
                        return Unit.f87273a;
                    case 1:
                        m mVar = (m) obj;
                        int i10 = FileUploadBottomSheetFragment.d2;
                        if (Intrinsics.e(mVar, j.f62332a)) {
                            fileUploadBottomSheetFragment.dismiss();
                        } else if (Intrinsics.e(mVar, k.f62333a)) {
                            fileUploadBottomSheetFragment.dismiss();
                            in.swiggy.android.feature.print.b bVarL1 = fileUploadBottomSheetFragment.L1();
                            in.swiggy.android.mvvm.services.k kVar2 = fileUploadBottomSheetFragment.b2;
                            if (kVar2 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            bVarL1.e("Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again", kVar2.getString(v.ok_got_it_txt), null, new in.swiggy.android.orderdetails.viewmodel.account.c(3, bVarL1, fileUploadBottomSheetFragment), null);
                            EventType eventType = EventType.IMPRESSION;
                            String str = fileUploadBottomSheetFragment.c2;
                            Pair pair = new Pair(EntityTileTextContainer.TITLE, "Sorry! File upload failed");
                            Pair pair2 = new Pair("errorType", "system error");
                            Collection collectionValues = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList3 = new ArrayList(b0.q(collectionValues, 10));
                            Iterator it5 = collectionValues.iterator();
                            while (it5.hasNext()) {
                                String str2 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it5.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str2 == null) {
                                    str2 = "";
                                }
                                arrayList3.add(str2);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL1, eventType, str, "impression-error-popup", p0.g(pair, pair2, new Pair("doc_type", q.d(arrayList3))), 8);
                        }
                        return Unit.f87273a;
                    case 2:
                        in.swiggy.android.tejas.commons.error.n nVar = (in.swiggy.android.tejas.commons.error.n) obj;
                        int i11 = FileUploadBottomSheetFragment.d2;
                        if (nVar == null || (strB = nVar.b()) == null) {
                            strB = "compliance";
                        }
                        if (nVar != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String strC = nVar.c();
                            if (strC != null && (strA = nVar.a()) != null) {
                                in.swiggy.android.feature.print.b bVarL2 = fileUploadBottomSheetFragment.L1();
                                in.swiggy.android.mvvm.services.k kVar3 = fileUploadBottomSheetFragment.b2;
                                if (kVar3 == null) {
                                    Intrinsics.l("resourcesService");
                                    throw null;
                                }
                                bVarL2.e(strC, strA, kVar3.getString(v.ok_got_it_txt), null, new in.swiggy.android.dls.compose.filterchip.dropdown.a((Object) fileUploadBottomSheetFragment, strC, (Object) strB, 16), null);
                            }
                            in.swiggy.android.feature.print.b bVarL3 = fileUploadBottomSheetFragment.L1();
                            EventType eventType2 = EventType.IMPRESSION;
                            String str3 = fileUploadBottomSheetFragment.c2;
                            Pair pair3 = new Pair("errorType", strB);
                            String strC2 = nVar.c();
                            if (strC2 == null) {
                                strC2 = "";
                            }
                            Pair pair4 = new Pair(EntityTileTextContainer.TITLE, strC2);
                            Collection collectionValues2 = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList4 = new ArrayList(b0.q(collectionValues2, 10));
                            Iterator it6 = collectionValues2.iterator();
                            while (it6.hasNext()) {
                                String str4 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it6.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList4.add(str4);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL3, eventType2, str3, "impression-error-popup", p0.g(pair3, pair4, new Pair("doc_type", q.d(arrayList4))), 8);
                        }
                        return Unit.f87273a;
                    default:
                        List list3 = (List) obj;
                        int i12 = FileUploadBottomSheetFragment.d2;
                        if (list3 != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String str5 = fileUploadBottomSheetFragment.c2;
                            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list3);
                            DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = new DocumentUploadStatusBottomSheetFragment();
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("arg_document_statuses", arrayList5);
                            if (str5 != null) {
                                bundle3.putString("arg_screen_name", str5);
                            }
                            documentUploadStatusBottomSheetFragment.setArguments(bundle3);
                            q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h);
                            in.swiggy.android.dodineoutwidgets.di.a.M(documentUploadStatusBottomSheetFragment, fileUploadBottomSheetFragment.getParentFragmentManager(), "DocumentUploadStatusBottomSheetFragment", false);
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((o) E1()).o.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(6, new Function1(this) { // from class: in.swiggy.android.print.f
            public final /* synthetic */ FileUploadBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DocumentMetaInfo documentMetaInfo;
                String docId;
                String strB;
                String strA;
                int i7 = i3;
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = this.b;
                switch (i7) {
                    case 0:
                        List list = (List) obj;
                        int i8 = FileUploadBottomSheetFragment.d2;
                        list.getClass();
                        List list2 = list;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                            arrayList2.add(batchValidateDocument != null ? batchValidateDocument.g() : null);
                        }
                        Bundle bundle2 = new Bundle();
                        if (Intrinsics.e(fileUploadBottomSheetFragment.c2, "store-menu-print-customize-instamart")) {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayList2));
                        } else {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(CollectionsKt.j0(arrayList2, q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h))));
                        }
                        in.swiggy.android.instamart.repository.k kVar = fileUploadBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) CollectionsKt.firstOrNull(arrayList2);
                        if (validateDocumentResponse != null && (documentMetaInfo = validateDocumentResponse.getDocumentMetaInfo()) != null && (docId = documentMetaInfo.getDocId()) != null) {
                            bundle2.putString("docId", docId);
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (((DocumentUploadStatus) it4.next()).b == DocumentUploadStatus.Status.ERROR) {
                                    bundle2.putParcelableArrayList("extra_document_status_info", new ArrayList<>(list));
                                }
                            }
                        }
                        FragmentActivity activity4 = fileUploadBottomSheetFragment.getActivity();
                        if (activity4 != null) {
                            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "print");
                            int i9 = PrintActivity.v;
                            androidx.camera.core.impl.utils.p.M(activity4, bundle2);
                            fileUploadBottomSheetFragment.dismiss();
                            activity4.finish();
                        }
                        return Unit.f87273a;
                    case 1:
                        m mVar = (m) obj;
                        int i10 = FileUploadBottomSheetFragment.d2;
                        if (Intrinsics.e(mVar, j.f62332a)) {
                            fileUploadBottomSheetFragment.dismiss();
                        } else if (Intrinsics.e(mVar, k.f62333a)) {
                            fileUploadBottomSheetFragment.dismiss();
                            in.swiggy.android.feature.print.b bVarL1 = fileUploadBottomSheetFragment.L1();
                            in.swiggy.android.mvvm.services.k kVar2 = fileUploadBottomSheetFragment.b2;
                            if (kVar2 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            bVarL1.e("Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again", kVar2.getString(v.ok_got_it_txt), null, new in.swiggy.android.orderdetails.viewmodel.account.c(3, bVarL1, fileUploadBottomSheetFragment), null);
                            EventType eventType = EventType.IMPRESSION;
                            String str = fileUploadBottomSheetFragment.c2;
                            Pair pair = new Pair(EntityTileTextContainer.TITLE, "Sorry! File upload failed");
                            Pair pair2 = new Pair("errorType", "system error");
                            Collection collectionValues = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList3 = new ArrayList(b0.q(collectionValues, 10));
                            Iterator it5 = collectionValues.iterator();
                            while (it5.hasNext()) {
                                String str2 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it5.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str2 == null) {
                                    str2 = "";
                                }
                                arrayList3.add(str2);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL1, eventType, str, "impression-error-popup", p0.g(pair, pair2, new Pair("doc_type", q.d(arrayList3))), 8);
                        }
                        return Unit.f87273a;
                    case 2:
                        in.swiggy.android.tejas.commons.error.n nVar = (in.swiggy.android.tejas.commons.error.n) obj;
                        int i11 = FileUploadBottomSheetFragment.d2;
                        if (nVar == null || (strB = nVar.b()) == null) {
                            strB = "compliance";
                        }
                        if (nVar != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String strC = nVar.c();
                            if (strC != null && (strA = nVar.a()) != null) {
                                in.swiggy.android.feature.print.b bVarL2 = fileUploadBottomSheetFragment.L1();
                                in.swiggy.android.mvvm.services.k kVar3 = fileUploadBottomSheetFragment.b2;
                                if (kVar3 == null) {
                                    Intrinsics.l("resourcesService");
                                    throw null;
                                }
                                bVarL2.e(strC, strA, kVar3.getString(v.ok_got_it_txt), null, new in.swiggy.android.dls.compose.filterchip.dropdown.a((Object) fileUploadBottomSheetFragment, strC, (Object) strB, 16), null);
                            }
                            in.swiggy.android.feature.print.b bVarL3 = fileUploadBottomSheetFragment.L1();
                            EventType eventType2 = EventType.IMPRESSION;
                            String str3 = fileUploadBottomSheetFragment.c2;
                            Pair pair3 = new Pair("errorType", strB);
                            String strC2 = nVar.c();
                            if (strC2 == null) {
                                strC2 = "";
                            }
                            Pair pair4 = new Pair(EntityTileTextContainer.TITLE, strC2);
                            Collection collectionValues2 = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList4 = new ArrayList(b0.q(collectionValues2, 10));
                            Iterator it6 = collectionValues2.iterator();
                            while (it6.hasNext()) {
                                String str4 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it6.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList4.add(str4);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL3, eventType2, str3, "impression-error-popup", p0.g(pair3, pair4, new Pair("doc_type", q.d(arrayList4))), 8);
                        }
                        return Unit.f87273a;
                    default:
                        List list3 = (List) obj;
                        int i12 = FileUploadBottomSheetFragment.d2;
                        if (list3 != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String str5 = fileUploadBottomSheetFragment.c2;
                            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list3);
                            DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = new DocumentUploadStatusBottomSheetFragment();
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("arg_document_statuses", arrayList5);
                            if (str5 != null) {
                                bundle3.putString("arg_screen_name", str5);
                            }
                            documentUploadStatusBottomSheetFragment.setArguments(bundle3);
                            q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h);
                            in.swiggy.android.dodineoutwidgets.di.a.M(documentUploadStatusBottomSheetFragment, fileUploadBottomSheetFragment.getParentFragmentManager(), "DocumentUploadStatusBottomSheetFragment", false);
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((o) E1()).t.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(6, new Function1(this) { // from class: in.swiggy.android.print.f
            public final /* synthetic */ FileUploadBottomSheetFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DocumentMetaInfo documentMetaInfo;
                String docId;
                String strB;
                String strA;
                int i7 = i4;
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = this.b;
                switch (i7) {
                    case 0:
                        List list = (List) obj;
                        int i8 = FileUploadBottomSheetFragment.d2;
                        list.getClass();
                        List list2 = list;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((DocumentUploadStatus) obj2).b == DocumentUploadStatus.Status.SUCCESS) {
                                arrayList.add(obj2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            BatchValidateDocument batchValidateDocument = ((DocumentUploadStatus) it3.next()).f62252e;
                            arrayList2.add(batchValidateDocument != null ? batchValidateDocument.g() : null);
                        }
                        Bundle bundle2 = new Bundle();
                        if (Intrinsics.e(fileUploadBottomSheetFragment.c2, "store-menu-print-customize-instamart")) {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayList2));
                        } else {
                            bundle2.putParcelableArrayList("extra_validated_document", new ArrayList<>(CollectionsKt.j0(arrayList2, q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h))));
                        }
                        in.swiggy.android.instamart.repository.k kVar = fileUploadBottomSheetFragment.Z1;
                        if (kVar == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        bundle2.putString("storeId", kVar.d());
                        ValidateDocumentResponse validateDocumentResponse = (ValidateDocumentResponse) CollectionsKt.firstOrNull(arrayList2);
                        if (validateDocumentResponse != null && (documentMetaInfo = validateDocumentResponse.getDocumentMetaInfo()) != null && (docId = documentMetaInfo.getDocId()) != null) {
                            bundle2.putString("docId", docId);
                        }
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (((DocumentUploadStatus) it4.next()).b == DocumentUploadStatus.Status.ERROR) {
                                    bundle2.putParcelableArrayList("extra_document_status_info", new ArrayList<>(list));
                                }
                            }
                        }
                        FragmentActivity activity4 = fileUploadBottomSheetFragment.getActivity();
                        if (activity4 != null) {
                            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                            com.swiggy.gandalf.widgets.v2.h.A("", "print");
                            int i9 = PrintActivity.v;
                            androidx.camera.core.impl.utils.p.M(activity4, bundle2);
                            fileUploadBottomSheetFragment.dismiss();
                            activity4.finish();
                        }
                        return Unit.f87273a;
                    case 1:
                        m mVar = (m) obj;
                        int i10 = FileUploadBottomSheetFragment.d2;
                        if (Intrinsics.e(mVar, j.f62332a)) {
                            fileUploadBottomSheetFragment.dismiss();
                        } else if (Intrinsics.e(mVar, k.f62333a)) {
                            fileUploadBottomSheetFragment.dismiss();
                            in.swiggy.android.feature.print.b bVarL1 = fileUploadBottomSheetFragment.L1();
                            in.swiggy.android.mvvm.services.k kVar2 = fileUploadBottomSheetFragment.b2;
                            if (kVar2 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            bVarL1.e("Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again", kVar2.getString(v.ok_got_it_txt), null, new in.swiggy.android.orderdetails.viewmodel.account.c(3, bVarL1, fileUploadBottomSheetFragment), null);
                            EventType eventType = EventType.IMPRESSION;
                            String str = fileUploadBottomSheetFragment.c2;
                            Pair pair = new Pair(EntityTileTextContainer.TITLE, "Sorry! File upload failed");
                            Pair pair2 = new Pair("errorType", "system error");
                            Collection collectionValues = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList3 = new ArrayList(b0.q(collectionValues, 10));
                            Iterator it5 = collectionValues.iterator();
                            while (it5.hasNext()) {
                                String str2 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it5.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str2 == null) {
                                    str2 = "";
                                }
                                arrayList3.add(str2);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL1, eventType, str, "impression-error-popup", p0.g(pair, pair2, new Pair("doc_type", q.d(arrayList3))), 8);
                        }
                        return Unit.f87273a;
                    case 2:
                        in.swiggy.android.tejas.commons.error.n nVar = (in.swiggy.android.tejas.commons.error.n) obj;
                        int i11 = FileUploadBottomSheetFragment.d2;
                        if (nVar == null || (strB = nVar.b()) == null) {
                            strB = "compliance";
                        }
                        if (nVar != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String strC = nVar.c();
                            if (strC != null && (strA = nVar.a()) != null) {
                                in.swiggy.android.feature.print.b bVarL2 = fileUploadBottomSheetFragment.L1();
                                in.swiggy.android.mvvm.services.k kVar3 = fileUploadBottomSheetFragment.b2;
                                if (kVar3 == null) {
                                    Intrinsics.l("resourcesService");
                                    throw null;
                                }
                                bVarL2.e(strC, strA, kVar3.getString(v.ok_got_it_txt), null, new in.swiggy.android.dls.compose.filterchip.dropdown.a((Object) fileUploadBottomSheetFragment, strC, (Object) strB, 16), null);
                            }
                            in.swiggy.android.feature.print.b bVarL3 = fileUploadBottomSheetFragment.L1();
                            EventType eventType2 = EventType.IMPRESSION;
                            String str3 = fileUploadBottomSheetFragment.c2;
                            Pair pair3 = new Pair("errorType", strB);
                            String strC2 = nVar.c();
                            if (strC2 == null) {
                                strC2 = "";
                            }
                            Pair pair4 = new Pair(EntityTileTextContainer.TITLE, strC2);
                            Collection collectionValues2 = ((o) fileUploadBottomSheetFragment.E1()).B.values();
                            ArrayList arrayList4 = new ArrayList(b0.q(collectionValues2, 10));
                            Iterator it6 = collectionValues2.iterator();
                            while (it6.hasNext()) {
                                String str4 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it6.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList4.add(str4);
                            }
                            in.swiggy.android.feature.print.b.d(bVarL3, eventType2, str3, "impression-error-popup", p0.g(pair3, pair4, new Pair("doc_type", q.d(arrayList4))), 8);
                        }
                        return Unit.f87273a;
                    default:
                        List list3 = (List) obj;
                        int i12 = FileUploadBottomSheetFragment.d2;
                        if (list3 != null) {
                            fileUploadBottomSheetFragment.dismiss();
                            String str5 = fileUploadBottomSheetFragment.c2;
                            ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list3);
                            DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = new DocumentUploadStatusBottomSheetFragment();
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelableArrayList("arg_document_statuses", arrayList5);
                            if (str5 != null) {
                                bundle3.putString("arg_screen_name", str5);
                            }
                            documentUploadStatusBottomSheetFragment.setArguments(bundle3);
                            q.c(((o) fileUploadBottomSheetFragment.E1()).f62340h);
                            in.swiggy.android.dodineoutwidgets.di.a.M(documentUploadStatusBottomSheetFragment, fileUploadBottomSheetFragment.getParentFragmentManager(), "DocumentUploadStatusBottomSheetFragment", false);
                        }
                        return Unit.f87273a;
                }
            }
        }));
        this.W = false;
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
    }
}
