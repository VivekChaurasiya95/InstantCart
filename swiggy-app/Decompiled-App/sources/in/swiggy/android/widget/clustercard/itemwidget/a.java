package in.swiggy.android.widget.clustercard.itemwidget;

import android.content.Context;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69351a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f69351a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f69351a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                int i3 = ItemPassClusterCardComponent.f69316e;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
                context.getClass();
                bucketKey$BucketKeyValue.getClass();
                return new in.swiggy.android.commonsui.utils.dls.c(-1, context, bucketKey$BucketKeyValue);
            default:
                in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q((View) obj);
                return new LabelViewAttributes(eVarQ.f32302a, eVarQ.b, eVarQ.f32303c, eVarQ.f32304d);
        }
    }
}
