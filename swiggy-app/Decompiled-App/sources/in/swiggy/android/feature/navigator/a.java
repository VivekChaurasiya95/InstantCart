package in.swiggy.android.feature.navigator;

import android.content.Context;
import android.content.Intent;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static void a(m mVar, Function0 function0) {
        mVar.getClass();
        LynxData lynxData = (LynxData) function0.invoke();
        lynxData.getClass();
        int requestCode = lynxData.getRequestCode();
        Context context = mVar.getContext();
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) LynxActivity.class);
        intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            mVar.q0(intent);
        } else {
            mVar.C(intent, requestCode);
        }
    }
}
