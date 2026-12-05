package npzhg;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.phonepe.intent.sdk.R;
import com.phonepe.intent.sdk.ui.UpiAppsSelectionDialogActivity;
import in.swiggy.dls.componentkit.menuitem.d0;
import jmjou.jmjou;
import krrvc.cqqlq;
import krrvc.rcibs;
import org.json.JSONObject;
import wlgrx.npzhg;

/* JADX INFO: loaded from: classes8.dex */
public final class irjuc extends BaseAdapter {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public final jmjou f88783chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final npzhg f88784cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final Activity f88785irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public final Dialog f88786jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public final cqqlq f88787rmqfk;

    public irjuc(Activity activity, npzhg npzhgVar, jmjou jmjouVar, UpiAppsSelectionDialogActivity.irjuc irjucVar) {
        this.f88785irjuc = activity;
        this.f88784cqqlq = npzhgVar;
        this.f88783chmha = jmjouVar;
        this.f88786jmjou = irjucVar;
        this.f88787rmqfk = (cqqlq) jmjouVar.irjuc(cqqlq.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void irjuc(rmqfk.cqqlq cqqlqVar, View view) {
        this.f88787rmqfk.cqqlq(this.f88787rmqfk.irjuc("SDK_UPI_APP_STARTED").irjuc("upiAppName", (String) cqqlqVar.get(AnalyticsAttribute.APP_NAME_ATTRIBUTE)));
        Intent intent = new Intent();
        String strIrjuc = cqqlqVar.irjuc();
        jmjou.irjuc irjucVar = (jmjou.irjuc) cqqlqVar.getObjectFactory().irjuc(jmjou.cqqlq.class);
        intent.setClassName(strIrjuc, irjucVar.irjuc().getString(cqqlqVar.irjuc(), null));
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse((String) rmqfk.irjuc.get((JSONObject) this.f88784cqqlq.get("data"), "redirectURL")));
        ((jmjou.irjuc) cqqlqVar.getObjectFactory().irjuc(jmjou.cqqlq.class)).irjuc("f2aa8191-1945-4b84-a511-6bdae6556280", cqqlqVar.irjuc());
        this.f88786jmjou.dismiss();
        this.f88785irjuc.startActivityForResult(intent, 1234);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f88784cqqlq.irjuc().size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return (rmqfk.cqqlq) this.f88784cqqlq.irjuc().get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return ((rmqfk.cqqlq) this.f88784cqqlq.irjuc().get(i2)).hashCode();
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        rmqfk.cqqlq cqqlqVar = (rmqfk.cqqlq) this.f88784cqqlq.irjuc().get(i2);
        Drawable applicationIcon = null;
        View viewInflate = View.inflate(this.f88785irjuc, R.layout.upi_apps_dialog_unit_item, null);
        ((TextView) viewInflate.findViewById(R.id.app_name)).setText((String) cqqlqVar.get(AnalyticsAttribute.APP_NAME_ATTRIBUTE));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.app_icon);
        String strIrjuc = cqqlqVar.irjuc();
        try {
            this.f88783chmha.getClass();
            applicationIcon = jmjou.f87239irjuc.getPackageManager().getApplicationIcon(strIrjuc);
        } catch (Exception e2) {
            rcibs.cqqlq("Utils", "Exception app name not found, exception message = {" + e2.getMessage() + "}");
        }
        imageView.setImageDrawable(applicationIcon);
        viewInflate.setOnClickListener(new d0(18, this, cqqlqVar));
        return viewInflate;
    }
}
