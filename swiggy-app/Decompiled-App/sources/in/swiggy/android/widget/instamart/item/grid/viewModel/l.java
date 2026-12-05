package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f74243a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ToolTipType f74244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f74245d;

    public l(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f74243a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f74245d = new ArrayList();
    }

    public final ToolTipTargetData a(List list, Function1 function1, boolean z) {
        Object next;
        list.getClass();
        if (list.isEmpty() || !z) {
            this.f74244c = null;
            return null;
        }
        ToolTipType toolTipType = this.f74244c;
        if (toolTipType != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (in.swiggy.android.widget.instamart.grid.di.a.C(((in.swiggy.dls.im.componentkit.items.tooltip.e) next).f84155a) != toolTipType);
            in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) next;
            if (eVar == null) {
                this.f74244c = null;
            } else {
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                if (in.swiggy.android.instamart_tooltip_kit.u.b(eVar.f84155a)) {
                    return (ToolTipTargetData) function1.invoke(eVar);
                }
            }
        }
        ArrayList arrayList = this.f74245d;
        arrayList.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            in.swiggy.dls.im.componentkit.items.tooltip.e eVar2 = (in.swiggy.dls.im.componentkit.items.tooltip.e) it2.next();
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            if (in.swiggy.android.instamart_tooltip_kit.u.b(eVar2.f84155a)) {
                arrayList.add(function1.invoke(eVar2));
            }
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        ToolTipTargetData toolTipTargetDataM = in.swiggy.android.instamart_tooltip_kit.u.m(arrayList, this.f74243a, this.b);
        if (toolTipTargetDataM != null) {
            this.f74244c = toolTipTargetDataM.f57105a;
        }
        return toolTipTargetDataM;
    }
}
