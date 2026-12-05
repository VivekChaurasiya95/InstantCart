package in.swiggy.android.databinding;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import com.newrelic.agent.android.util.Streams;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41370a;
    public in.swiggy.android.feature.diagnostics.filestorage.a b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41370a) {
            case 0:
                in.swiggy.android.feature.diagnostics.filestorage.a aVar = this.b;
                in.swiggy.android.feature.diagnostics.filestorage.b bVar = aVar.D;
                String string = aVar.a4().getString("storage_email_dao", "{\"emailIds\": [\"\"], \"subject\": \"Storage logs for \", \"body\": \"Hi ,\\nP.F.A user storage logs\"}");
                if (string == null) {
                    string = "";
                }
                in.swiggy.android.feature.diagnostics.filestorage.c cVar = (in.swiggy.android.feature.diagnostics.filestorage.c) kotlin.jvm.internal.m.t().a(string, in.swiggy.android.feature.diagnostics.filestorage.c.class);
                Intent intent = new Intent("android.intent.action.SENDTO");
                intent.setData(Uri.parse("mailto:"));
                intent.putExtra("android.intent.extra.EMAIL", (String[]) cVar.getEmailIds().toArray(new String[0]));
                intent.putExtra("android.intent.extra.SUBJECT", cVar.getSubject() + aVar.E.f());
                intent.addFlags(268435456);
                File fileP4 = aVar.p4();
                bVar.getClass();
                in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) bVar.f12629a;
                intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(mVar.getActivity(), mVar.getF30397e().getPackageName() + ".dataprovider", fileP4));
                intent.putExtra("android.intent.extra.TEXT", cVar.getCom.newrelic.agent.android.util.Constants.SessionReplay.OFFLINE_KEY_BODY java.lang.String());
                intent.addFlags(1);
                List<ResolveInfo> listQueryIntentActivities = mVar.getF30397e().getPackageManager().queryIntentActivities(intent, Streams.DEFAULT_BUFFER_SIZE);
                listQueryIntentActivities.getClass();
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    String str = it.next().activityInfo.packageName;
                    Context f30397e = mVar.getF30397e();
                    Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                    f30397e.grantUriPermission(str, parcelableExtra instanceof Uri ? (Uri) parcelableExtra : null, 1);
                }
                mVar.startActivity(intent);
                break;
            default:
                ((in.swiggy.android.mvvm.services.m) this.b.D.f12629a).l1();
                break;
        }
        return null;
    }
}
