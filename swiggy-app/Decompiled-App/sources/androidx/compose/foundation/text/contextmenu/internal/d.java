package androidx.compose.foundation.text.contextmenu.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.layout.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4604a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4605c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f4604a = i2;
        this.f4605c = obj;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PendingIntent.CanceledException {
        int i2 = this.f4604a;
        Object obj = this.b;
        Object obj2 = this.f4605c;
        switch (i2) {
            case 0:
                ((Ref$ObjectRef) obj2).f87429a = ((Function0) obj).invoke();
                return Unit.f87273a;
            case 1:
                return new androidx.compose.ui.unit.k(com.facebook.appevents.c.T(((androidx.compose.foundation.text.contextmenu.provider.e) obj2).J0((c0) ((Function0) obj).invoke())));
            case 2:
                ((androidx.compose.foundation.text.contextmenu.data.d) obj2).f4588d.invoke((androidx.compose.foundation.text.contextmenu.data.g) obj);
                return Unit.f87273a;
            default:
                com.google.android.gms.common.wrappers.b.d((Context) obj2, (TextClassification) obj);
                return Unit.f87273a;
        }
    }
}
