package androidx.compose.animation.graphics.vector;

import android.view.View;
import androidx.core.view.o0;
import androidx.core.view.x0;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.location.ActivityTransition;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.discovery.pageviewmodels.j0;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Comparator {
    public static final /* synthetic */ d b = new d(13);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d f2756c = new d(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2757a;

    public /* synthetic */ d(int i2) {
        this.f2757a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2757a) {
            case 0:
                return Integer.valueOf(((y) obj).f2789a).compareTo(Integer.valueOf(((y) obj2).f2789a));
            case 1:
                return Float.valueOf(((k) obj).f2762a).compareTo(Float.valueOf(((k) obj2).f2762a));
            case 2:
                return Integer.compare(((androidx.constraintlayout.core.motion.utils.g) obj).f9037a, ((androidx.constraintlayout.core.motion.utils.g) obj2).f9037a);
            case 3:
                WeakHashMap weakHashMap = x0.f10008a;
                float fG = o0.g((View) obj);
                float fG2 = o0.g((View) obj2);
                if (fG > fG2) {
                    return -1;
                }
                return fG < fG2 ? 1 : 0;
            case 4:
                return kotlin.comparisons.a.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 5:
                return kotlin.comparisons.a.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 6:
                return kotlin.comparisons.a.b(((androidx.room.util.c) obj).f11897a, ((androidx.room.util.c) obj2).f11897a);
            case 7:
                return kotlin.comparisons.a.b(((androidx.room.util.e) obj).f11907a, ((androidx.room.util.e) obj2).f11907a);
            case 8:
                return ((androidx.viewpager.widget.c) obj).b - ((androidx.viewpager.widget.c) obj2).b;
            case 9:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 10:
                return ((byte[]) obj).length - ((byte[]) obj2).length;
            case 11:
                List list = com.google.android.gms.ads.t.f20265c;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            case 12:
                return ((com.google.android.gms.analytics.j) obj).getClass().getCanonicalName().compareTo(((com.google.android.gms.analytics.j) obj2).getClass().getCanonicalName());
            case 13:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 15:
                Feature feature = (Feature) obj2;
                Feature feature2 = (Feature) obj;
                return !feature2.f20572a.equals(feature.f20572a) ? feature2.f20572a.compareTo(feature.f20572a) : Long.compare(feature2.a(), feature.a());
            case 16:
                ActivityTransition activityTransition = (ActivityTransition) obj;
                ActivityTransition activityTransition2 = (ActivityTransition) obj2;
                c0.i(activityTransition);
                c0.i(activityTransition2);
                int i2 = activityTransition.f21083a;
                int i3 = activityTransition2.f21083a;
                if (i2 == i3) {
                    int i4 = activityTransition.b;
                    int i5 = activityTransition2.b;
                    if (i4 == i5) {
                        return 0;
                    }
                    if (i4 >= i5) {
                        return 1;
                    }
                } else if (i2 >= i3) {
                    return 1;
                }
                return -1;
            case 17:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 18:
                return Integer.valueOf(((com.swiggy.android.dw.renderer.view.utils.e) obj).b).compareTo(Integer.valueOf(((com.swiggy.android.dw.renderer.view.utils.e) obj2).b));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Integer.valueOf(((in.swiggy.android.commonsui.model.a) ((Map.Entry) obj2).getValue()).f32298c.getRank()).compareTo(Integer.valueOf(((in.swiggy.android.commonsui.model.a) ((Map.Entry) obj).getValue()).f32298c.getRank()));
            case 20:
                return Boolean.valueOf(((in.swiggy.android.compose.instamart.print.composable.v) obj).b).compareTo(Boolean.valueOf(((in.swiggy.android.compose.instamart.print.composable.v) obj2).b));
            case 21:
                return Long.valueOf(((in.swiggy.android.mrocrouton.a) obj).f57483h).compareTo(Long.valueOf(((in.swiggy.android.mrocrouton.a) obj2).f57483h));
            case 22:
                return ((in.swiggy.android.composer.feature.referral.data.b) obj).f38145a.compareTo(((in.swiggy.android.composer.feature.referral.data.b) obj2).f38145a);
            case 23:
                return Long.valueOf(((MroCartEntry) obj2).getCreatedAt()).compareTo(Long.valueOf(((MroCartEntry) obj).getCreatedAt()));
            case 24:
                return Integer.valueOf(((j0) obj).f42240a).compareTo(Integer.valueOf(((j0) obj2).f42240a));
            case 25:
                return Integer.valueOf(((j0) obj).f42240a).compareTo(Integer.valueOf(((j0) obj2).f42240a));
            case 26:
                Integer num = ((in.swiggy.android.dodigitalmenu.curation.a) obj).f45874a.f61136h;
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                Integer num2 = ((in.swiggy.android.dodigitalmenu.curation.a) obj2).f45874a.f61136h;
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Integer num3 = ((in.swiggy.android.dodigitalmenu.curation.a) obj).f45874a.f61136h;
                Integer numValueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : Integer.MAX_VALUE);
                Integer num4 = ((in.swiggy.android.dodigitalmenu.curation.a) obj2).f45874a.f61136h;
                return numValueOf2.compareTo(Integer.valueOf(num4 != null ? num4.intValue() : Integer.MAX_VALUE));
            case 28:
                return kotlin.comparisons.a.b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            default:
                return kotlin.comparisons.a.b((Integer) ((Pair) obj).f87263a, (Integer) ((Pair) obj2).f87263a);
        }
    }
}
