package in.swiggy.android.feature.datasharing;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.cloudbridge.c;
import com.google.android.play.core.appupdate.b;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.feature.logout.a;
import in.swiggy.android.repositories.saveablecontexts.ShareableData;
import in.swiggy.android.repositories.saveablecontexts.e;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.utils.c0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/datasharing/DataShareActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class DataShareActivity extends AppCompatActivity implements TraceFieldInterface {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f48280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f48281j;

    public final void C0() {
        ShareableData shareableData;
        try {
            SharedPreferences sharedPreferencesF = a.F(this);
            sharedPreferencesF.getClass();
            String string = sharedPreferencesF.getString("user.PRODUCTION", "");
            if (string == null) {
                string = "";
            }
            f fVar = b.t0(string) ? null : (f) in.swiggy.android.tejas.commons.utils.a.a().a(string, f.class);
            String string2 = getSharedPreferences("address_store_impl_pref", 0).getString("ADDRESS_LIST", "");
            List list = b.t0(string2) ? EmptyList.f87280a : (List) in.swiggy.android.tejas.commons.utils.a.a().b(string2, new TypeToken<List<? extends Address>>() { // from class: in.swiggy.android.feature.datasharing.DataShareActivity$fetchAddressList$1
            }.getType());
            if (list == null || fVar == null) {
                shareableData = null;
            } else {
                g gVar = this.f48280i;
                if (gVar == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                String strE = gVar.e();
                g gVar2 = this.f48280i;
                if (gVar2 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                String strF = gVar2.f();
                g gVar3 = this.f48280i;
                if (gVar3 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                shareableData = new ShareableData(strE, strF, gVar3.d(), fVar.K(), fVar.L(), fVar.t(), list, fVar.q(), fVar.G());
            }
            Intent intent = new Intent(getPackageName() + ".ACTION_RETURN_FILE");
            ShareableData.Companion.getClass();
            intent.putExtra(e.a(), shareableData != null ? m.t().c(shareableData) : null);
            setResult(-1, intent);
        } catch (Exception e2) {
            w.l("DataShareActivity", e2);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DataShareActivity");
        try {
            TraceMachine.enterMethod(null, "DataShareActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DataShareActivity#onCreate", null);
        }
        c.A(this);
        super.onCreate(bundle);
        try {
            try {
                String callingPackage = getCallingPackage();
                if (callingPackage != null) {
                    String packageName = getPackageName();
                    packageName.getClass();
                    this.f48281j = c0.k(this, packageName).equals(c0.k(this, callingPackage));
                }
                w.e("DataShareActivity", "DataShare : Signatures are equal : " + this.f48281j);
                if (this.f48281j) {
                    C0();
                } else {
                    setResult(0, null);
                }
            } catch (Exception e2) {
                setResult(0, null);
                w.i("DataShareActivity", "Error message is: " + e2.getMessage(), e2);
            }
            finish();
        } finally {
            finish();
            TraceMachine.exitMethod();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
