package in.swiggy.android.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/activities/PrintActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/feature/print/viewmodels/m;", "Lin/swiggy/android/commonapp/databinding/g;", "", "<init>", "()V", "androidx/camera/core/impl/utils/p", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintActivity extends BaseMvvmActivity<in.swiggy.android.feature.print.viewmodels.m, in.swiggy.android.commonapp.databinding.g> {
    public static final /* synthetic */ int v = 0;

    public PrintActivity() {
        super(in.swiggy.android.print.t.activity_print, kotlin.jvm.internal.q.a(in.swiggy.android.feature.print.viewmodels.m.class));
    }

    public final void U0(Intent intent) {
        ArrayList parcelableArrayListExtra = intent != null ? intent.getParcelableArrayListExtra("extra_document_status_info") : null;
        if (parcelableArrayListExtra != null) {
            int i2 = DocumentUploadStatusBottomSheetFragment.e2;
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.instamart_widgets.di.a.y(new ArrayList(parcelableArrayListExtra)), getSupportFragmentManager(), "DocumentUploadStatusBottomSheetFragment", false);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList parcelableArrayListExtra;
        super.onCreate(bundle);
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(-1, this);
        Intent intent = getIntent();
        if (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_validated_document")) == null) {
            finish();
        } else {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(parcelableArrayListExtra, 10));
            Iterator it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                arrayList.add(((ValidateDocumentResponse) it.next()).getDocumentMetaInfo());
            }
            Bundle extras = intent.getExtras();
            int i2 = PrintPreviewFragment.A0;
            PrintPreviewFragment printPreviewFragmentQ = in.swiggy.android.widgetlist.menufooter.di.a.q(extras);
            if (extras != null) {
                extras.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayList));
                String stringExtra = getIntent().getStringExtra("storeId");
                if (stringExtra != null) {
                    extras.putString("storeId", stringExtra);
                }
                String stringExtra2 = getIntent().getStringExtra("docId");
                if (stringExtra2 != null) {
                    extras.putString("docId", stringExtra2);
                }
            } else {
                extras = null;
            }
            printPreviewFragmentQ.setArguments(extras);
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.j(in.swiggy.android.print.s.print_frame, printPreviewFragmentQ, "PrintFragment");
            q1VarBeginTransaction.d("PrintFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
        U0(getIntent());
        getOnBackPressedDispatcher().b(new androidx.activity.compose.internal.b(this, 2), this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        in.swiggy.android.feature.print.viewmodels.z zVar;
        intent.getClass();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_validated_document");
        if (parcelableArrayListExtra != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(parcelableArrayListExtra, 10));
            Iterator it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                arrayList.add(((ValidateDocumentResponse) it.next()).getDocumentMetaInfo());
            }
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("PrintFragment");
            if (fragmentFindFragmentByTag != null) {
                PrintPreviewFragment printPreviewFragment = fragmentFindFragmentByTag instanceof PrintPreviewFragment ? (PrintPreviewFragment) fragmentFindFragmentByTag : null;
                if (printPreviewFragment != null && (zVar = (in.swiggy.android.feature.print.viewmodels.z) printPreviewFragment.u1()) != null) {
                    zVar.X3(arrayList);
                }
            }
        }
        U0(intent);
        super.onNewIntent(intent);
    }
}
