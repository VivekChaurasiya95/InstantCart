package in.swiggy.android.compose.instamart.print;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.compose.instamart.print.viewmodel.h;
import in.swiggy.android.compose.screen.host.DocPreviewRouteItem;
import in.swiggy.android.compose.screen.host.DocUploadStatusRouteItem;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.FileInfo;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final ArrayList a(h hVar) {
        String docId;
        hVar.getClass();
        ArrayList arrayList = hVar.f33687a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DocumentMetaInfo documentMetaInfo = ((ValidateDocumentResponse) it.next()).getDocumentMetaInfo();
            DocPreviewRouteItem docPreviewRouteItem = null;
            if (documentMetaInfo != null && (docId = documentMetaInfo.getDocId()) != null) {
                docPreviewRouteItem = new DocPreviewRouteItem(documentMetaInfo.getPageCount(), documentMetaInfo.getCopies(), documentMetaInfo.getSize(), docId, documentMetaInfo.getName(), documentMetaInfo.getType(), documentMetaInfo.getThumbnailPath(), documentMetaInfo.getOrientation(), documentMetaInfo.getPrintColor(), documentMetaInfo.getPrintBothSides());
            }
            if (docPreviewRouteItem != null) {
                arrayList2.add(docPreviewRouteItem);
            }
        }
        return arrayList2;
    }

    public static final List b(h hVar) {
        ArrayList arrayList;
        hVar.getClass();
        ArrayList<DocumentUploadStatus> arrayList2 = hVar.b;
        if (arrayList2 != null) {
            arrayList = new ArrayList(b0.q(arrayList2, 10));
            for (DocumentUploadStatus documentUploadStatus : arrayList2) {
                FileInfo fileInfo = documentUploadStatus.f62249a;
                arrayList.add(new DocUploadStatusRouteItem(fileInfo.getFileName(), documentUploadStatus.f62250c, fileInfo.getDocId(), (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(fileInfo.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null)), documentUploadStatus.b == DocumentUploadStatus.Status.SUCCESS, documentUploadStatus.f62251d));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? EmptyList.f87280a : arrayList;
    }
}
