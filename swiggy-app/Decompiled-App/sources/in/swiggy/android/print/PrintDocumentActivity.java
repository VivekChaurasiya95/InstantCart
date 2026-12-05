package in.swiggy.android.print;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.print.data.FileInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/print/PrintDocumentActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/print/p;", "Lin/swiggy/android/commonapp/databinding/g;", "<init>", "()V", "in/swiggy/android/widget/rxcards/viewmodels/rig/h", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintDocumentActivity extends BaseMvvmActivity<p, in.swiggy.android.commonapp.databinding.g> {
    public static final /* synthetic */ int E = 0;
    public String A;
    public boolean B;
    public List C;
    public final androidx.activity.result.b D;
    public in.swiggy.android.mvvm.services.k v;
    public in.swiggy.android.analytics.interfaces.a w;
    public in.swiggy.android.instamart.repository.k x;
    public in.swiggy.android.analytics.newrelic.b y;
    public String z;

    public PrintDocumentActivity() {
        super(t.activity_print_document, kotlin.jvm.internal.q.a(p.class));
        this.z = "";
        this.A = "";
        this.C = EmptyList.f87280a;
        this.D = registerForActivityResult(new androidx.activity.result.contract.k(2), new androidx.activity.compose.d(this, 5));
    }

    public final ArrayList U0(ArrayList arrayList) {
        FileInfo fileInfo;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                String string = UUID.randomUUID().toString();
                string.getClass();
                String strW0 = W0(uri);
                String type = getContentResolver().getType(uri);
                if (type == null) {
                    type = Constants.Network.ContentType.OCTET_STREAM;
                }
                fileInfo = new FileInfo(uri, string, strW0, type);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("PrintDocumentActivity", e2);
                in.swiggy.android.analytics.newrelic.b bVarY0 = Y0();
                Pair pair = new Pair("exception_source", "convertUrisToFileInfos");
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                bVarY0.h("print_activity_exception", p0.g(pair, new Pair("error_message", message)));
                fileInfo = null;
            }
            if (fileInfo != null) {
                arrayList2.add(fileInfo);
            }
        }
        return arrayList2;
    }

    public final String W0(Uri uri) {
        Cursor cursorQuery = getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("_display_name");
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndex);
                cursorQuery.close();
                if (string != null) {
                    return string;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(cursorQuery, th);
                    throw th2;
                }
            }
        }
        String lastPathSegment = uri.getLastPathSegment();
        return lastPathSegment == null ? "unknown" : lastPathSegment;
    }

    public final in.swiggy.android.analytics.newrelic.b Y0() {
        in.swiggy.android.analytics.newrelic.b bVar = this.y;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k a1() {
        in.swiggy.android.mvvm.services.k kVar = this.v;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void c1(ArrayList arrayList) {
        long j2;
        int i2;
        try {
            in.swiggy.android.feature.a aVarR3 = ((p) D0()).R3();
            Integer intOrNull = StringsKt.toIntOrNull(aVarR3.getFileLimit());
            int iIntValue = intOrNull != null ? intOrNull.intValue() : Integer.parseInt("30");
            Integer intOrNull2 = StringsKt.toIntOrNull(aVarR3.getIndividualFileSizeMB());
            int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : Integer.parseInt("25");
            Integer intOrNull3 = StringsKt.toIntOrNull(aVarR3.getFileSizeLimitMB());
            int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : Integer.parseInt("100");
            long j3 = iIntValue2 * 1000000;
            long j4 = 1000000 * iIntValue3;
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((FileInfo) it.next()).getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                if (str == null) {
                    str = "";
                }
                arrayList2.add(str);
            }
            this.C = arrayList2;
            if (arrayList.size() > iIntValue) {
                d1("file_count", a1().d(v.file_count_exceeds_limit, Integer.valueOf(iIntValue)), a1().d(v.file_count_exceeds_limit_desc, Integer.valueOf(iIntValue)));
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            long j5 = 0;
            while (it2.hasNext()) {
                FileInfo fileInfo = (FileInfo) it2.next();
                try {
                    Cursor cursorQuery = getContentResolver().query(fileInfo.getUri(), null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("_size");
                            cursorQuery.moveToFirst();
                            long j6 = cursorQuery.getLong(columnIndex);
                            cursorQuery.close();
                            j2 = j6;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                com.facebook.appevents.c.j(cursorQuery, th);
                                throw th2;
                            }
                        }
                    } else {
                        j2 = 0;
                    }
                } catch (Exception unused) {
                }
                if (j2 > j3) {
                    i2 = iIntValue2;
                    arrayList3.add(new DocumentUploadStatus(fileInfo, DocumentUploadStatus.Status.ERROR, a1().d(v.file_size_exceeds_limit, fileInfo.getFileName(), Integer.valueOf(i2)), 16));
                } else {
                    i2 = iIntValue2;
                    j5 += j2;
                    arrayList3.add(new DocumentUploadStatus(fileInfo, DocumentUploadStatus.Status.UPLOADING, null, 28));
                }
                iIntValue2 = i2;
                iIntValue3 = iIntValue3;
            }
            int i3 = iIntValue3;
            if (j5 > j4) {
                d1("total_size", a1().d(v.total_file_size_exceeds_limit, Integer.valueOf(i3)), a1().d(v.total_file_size_exceeds_limit_desc, Integer.valueOf(i3)));
            } else {
                f1(new ArrayList(arrayList3));
            }
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVarY0 = Y0();
            Pair pair = new Pair("exception_source", "handleSelectedFiles");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            bVarY0.h("print_activity_exception", p0.g(pair, new Pair("error_message", message)));
            d1("system error", "Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again");
        }
    }

    public final void d1(String str, String str2, String str3) {
        CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, str2, str3, a1().getString(v.ok_got_it_txt), null, true, true, false, true, ThemeType.INSTAMART_LIGHT, null, 25216);
        customDialogV4M.A1(new in.swiggy.android.notificationkit.utils.j(2, this, str, str2));
        customDialogV4M.show(getSupportFragmentManager(), "PrintActivity");
        in.swiggy.android.analytics.interfaces.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String str4 = this.z;
        Pair pair = new Pair("bl", "IM");
        in.swiggy.android.instamart.repository.k kVar = this.x;
        if (kVar != null) {
            aVar.a(aVar.v(9999, str4, "impression-error-popup", "-", p0.g(pair, new Pair("storeID", kVar.d()), new Pair("errorType", str), new Pair(EntityTileTextContainer.TITLE, str2), new Pair("doc_type", q.d(this.C)))));
        } else {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final void f1(ArrayList arrayList) {
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            if ((inputMethodManager != null ? Boolean.valueOf(inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0)) : null) == null) {
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
                }
            }
        } else if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
        }
        View currentFocus2 = getCurrentFocus();
        if (currentFocus2 != null) {
            currentFocus2.clearFocus();
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new PrintDocumentActivity$showUploadBottomSheet$1(this, arrayList, null), 3);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("screenName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.z = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("storeId");
        this.A = stringExtra2 != null ? stringExtra2 : "";
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
        }
        in.swiggy.android.instamart.repository.k kVar = this.x;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        kVar.f54095e = this.A;
        try {
            ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("shared_file_uris_for_print");
            if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                ArrayList arrayListU0 = U0(parcelableArrayListExtra);
                if (!arrayListU0.isEmpty()) {
                    c1(new ArrayList(arrayListU0));
                    this.B = true;
                    return;
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVarY0 = Y0();
            Pair pair = new Pair("exception_source", "handleSharedFilesFromBundle");
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            bVarY0.h("print_activity_exception", p0.g(pair, new Pair("error_message", message)));
            d1("system error", "Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again");
        }
        try {
            in.swiggy.android.feature.a aVarR3 = ((p) D0()).R3();
            List listSplit$default = StringsKt__StringsKt.split$default(aVarR3.getAllowedMimeTypes(), new String[]{","}, false, 0, 6, null);
            boolean z = Boolean.parseBoolean(aVarR3.getAllowMultipleFiles());
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) listSplit$default.toArray(new String[0]));
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
            this.D.a(intent);
        } catch (Exception e3) {
            in.swiggy.android.analytics.newrelic.b bVarY1 = Y0();
            Pair pair2 = new Pair("exception_source", "launchFilePicker");
            String message2 = e3.getMessage();
            if (message2 == null) {
                message2 = e3.getClass().getSimpleName();
            }
            bVarY1.h("print_activity_exception", p0.g(pair2, new Pair("error_message", message2)));
            d1("system error", "Sorry! File upload failed", "We failed to upload your file because of system error. Please try uploading again");
        }
    }
}
