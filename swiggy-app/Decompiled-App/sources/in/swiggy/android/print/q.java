package in.swiggy.android.print;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import in.swiggy.android.tejas.print.data.ValidationStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q {
    public static final String a(List list) {
        list.getClass();
        List<DocumentUploadStatus> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (DocumentUploadStatus documentUploadStatus : list2) {
            String docId = documentUploadStatus.f62249a.getDocId();
            if (docId == null) {
                docId = "";
            }
            boolean z = false;
            String str = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(documentUploadStatus.f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
            String str2 = str != null ? str : "";
            if (documentUploadStatus.b == DocumentUploadStatus.Status.SUCCESS) {
                z = true;
            }
            arrayList.add(p0.g(new Pair("doc_id", docId), new Pair("doc_type", str2), new Pair("is_success", Boolean.valueOf(z)), new Pair("error_type", documentUploadStatus.f62251d)));
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
        strC.getClass();
        return strC;
    }

    public static final String b(String str) {
        int iV;
        str.getClass();
        if (str.length() == 0 || (iV = StringsKt.V(str, FilenameUtils.EXTENSION_SEPARATOR, 0, 6)) < 0 || iV >= str.length() - 1) {
            return null;
        }
        String lowerCase = str.substring(iV + 1).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static final ArrayList c(y yVar) {
        Iterable<in.swiggy.android.imCart.data.l> iterable;
        ValidateDocumentResponse validateDocumentResponse;
        String orientation;
        String color;
        yVar.getClass();
        e0 cart = yVar.getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        if (c0Var == null || (iterable = c0Var.f52017a.b) == null) {
            iterable = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.imCart.data.l lVar : iterable) {
            Variation variation = lVar.f52274c;
            if (variation.isPrintItem()) {
                ValidationStatus validationStatus = ValidationStatus.VALIDATION_STATUS_VALID;
                String name = variation.getName();
                PrintAttributes printAttributes = variation.getPrintAttributes();
                int noOfPagesPerCopy = printAttributes != null ? printAttributes.getNoOfPagesPerCopy() : 0;
                PrintAttributes printAttributes2 = variation.getPrintAttributes();
                String docId = printAttributes2 != null ? printAttributes2.getDocId() : null;
                PrintAttributes printAttributes3 = variation.getPrintAttributes();
                boolean z = !Intrinsics.e(printAttributes3 != null ? printAttributes3.getSides() : null, "SINGLE");
                PrintAttributes printAttributes4 = variation.getPrintAttributes();
                String str = (printAttributes4 == null || (color = printAttributes4.getColor()) == null) ? "" : color;
                PrintAttributes printAttributes5 = variation.getPrintAttributes();
                validateDocumentResponse = new ValidateDocumentResponse(validationStatus, null, new DocumentMetaInfo(noOfPagesPerCopy, lVar.b, 0L, name, "", null, docId, (printAttributes5 == null || (orientation = printAttributes5.getOrientation()) == null) ? "" : orientation, str, z));
            } else {
                validateDocumentResponse = null;
            }
            if (validateDocumentResponse != null) {
                arrayList.add(validateDocumentResponse);
            }
        }
        return arrayList;
    }

    public static final String d(List list) {
        list.getClass();
        String string = JSONArrayInstrumentation.toString(new JSONArray((Collection) list));
        string.getClass();
        return string;
    }
}
