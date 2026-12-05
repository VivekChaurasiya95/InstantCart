package in.swiggy.android.track.v4.service;

import android.graphics.Paint;
import androidx.compose.runtime.z2;
import androidx.lifecycle.MutableLiveData;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.view.filtergroup.FilterGroup;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67135a;

    public /* synthetic */ a0(int i2) {
        this.f67135a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f67135a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return Unit.f87273a;
            case 2:
                return Unit.f87273a;
            case 3:
                return new MutableLiveData(ButtonType.Tertiary);
            case 4:
                return Unit.f87273a;
            case 5:
                return Long.valueOf(System.currentTimeMillis());
            case 6:
                int i2 = ContextualTriggerView.f68150k;
                return Boolean.FALSE;
            case 7:
                int i3 = FilterGroup.f68211g;
                return Unit.f87273a;
            case 8:
                Paint paint = new Paint(1);
                paint.setColor(-1);
                paint.setStyle(Paint.Style.FILL);
                return paint;
            case 9:
                z1 z1Var = z1.f88597a;
                return new r0(z1Var, z1Var);
            case 10:
                return (HashMap) in.swiggy.android.web.intentChooser.f.f68575a.getF87262a();
            case 11:
                return (HashMap) in.swiggy.android.web.intentChooser.f.b.getF87262a();
            case 12:
                return p0.e(new Pair(in.swiggy.android.web.intentChooser.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.web.f.custom_intent_chooser_item)));
            case 13:
                return p0.e(new Pair(in.swiggy.android.web.intentChooser.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.web.f.custom_intent_chooser_item_v2)));
            case 14:
                return 1;
            case 15:
                in.swiggy.android.web.tejas.filedownload.a aVar = in.swiggy.android.web.tejas.filedownload.a.f68618a;
                return "https://s3-ap-southeast-1.amazonaws.com";
            case 16:
                return p0.e(new Pair(in.swiggy.android.widget.clustercard.itemwidget.tab.d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.widget.clustercard.y.grid_items_collection_cluster_card_tab_item)));
            case 17:
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                z2 z2Var = in.swiggy.android.widget.compose.kit.l.f69923a;
                return Boolean.FALSE;
            case 20:
                z2 z2Var2 = in.swiggy.android.widget.compose.kit.t.f69965a;
                return in.swiggy.android.widget.compose.kit.s.f69955d;
            case 21:
                z2 z2Var3 = in.swiggy.android.widget.compose.kit.z.f70004a;
                return null;
            case 22:
                return androidx.compose.runtime.t.p(Boolean.TRUE);
            case 23:
                return Unit.f87273a;
            case 24:
                return Unit.f87273a;
            case 25:
                return Float.valueOf(1.0f);
            case 26:
                return new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(11);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return p0.c();
            default:
                return Unit.f87273a;
        }
    }
}
