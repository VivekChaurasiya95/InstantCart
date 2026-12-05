package in.swiggy.android.swiggylynx.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.d2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66009a;
    public final /* synthetic */ LynxActivity b;

    public /* synthetic */ j(LynxActivity lynxActivity, int i2) {
        this.f66009a = i2;
        this.b = lynxActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66009a;
        LynxActivity lynxActivity = this.b;
        switch (i2) {
            case 0:
                Intent intent = lynxActivity.getIntent();
                if (intent == null) {
                    d2.o(lynxActivity, "Activity ", " has a null Intent");
                    return null;
                }
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    return extras;
                }
                d2.i("Activity ", lynxActivity, " has null extras in ", intent);
                return null;
            default:
                Intent intent2 = lynxActivity.getIntent();
                if (intent2 == null) {
                    d2.o(lynxActivity, "Activity ", " has a null Intent");
                    return null;
                }
                Bundle extras2 = intent2.getExtras();
                if (extras2 != null) {
                    return extras2;
                }
                d2.i("Activity ", lynxActivity, " has null extras in ", intent2);
                return null;
        }
    }
}
