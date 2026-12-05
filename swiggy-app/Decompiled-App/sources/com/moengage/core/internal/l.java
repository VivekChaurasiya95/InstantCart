package com.moengage.core.internal;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.widget.Toast;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.fragments.LaterDialogFragment;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24151a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f24152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24153d;

    public /* synthetic */ l(Object obj, Serializable serializable, Object obj2, int i2) {
        this.f24151a = i2;
        this.b = obj;
        this.f24152c = serializable;
        this.f24153d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.f24151a;
        Object obj = this.f24153d;
        Serializable serializable = this.f24152c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                Activity activity = (Activity) obj2;
                String str = (String) serializable;
                t tVar = (t) obj;
                ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("coupon code", str));
                if (!StringsKt.T("Coupon code copied to clipboard")) {
                    Toast.makeText(activity, "Coupon code copied to clipboard", 0).show();
                }
                androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
                aVar.a(str, "coupon_code");
                String str2 = tVar.f24462a.f24344a;
                str2.getClass();
                t tVarB = q.b(str2);
                if (tVarB != null) {
                    tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, activity, "EVENT_ACTION_COUPON_CODE_COPY", aVar, 2)));
                    break;
                }
                break;
            default:
                ((LaterDialogFragment) obj2).lambda$onCreateDialog$2((LinkedHashMap) serializable, (CharSequence[]) obj, dialogInterface, i2);
                break;
        }
    }
}
