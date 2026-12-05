package in.swiggy.android.instamart_tooltip_kit;

import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.Comparator;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54400a;

    public /* synthetic */ n1(int i2) {
        this.f54400a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f54400a) {
            case 0:
                Integer num = 0;
                ToolTipType toolTipType = (ToolTipType) ((Pair) obj2).f87263a;
                Map map = o1.f54403c;
                Integer num2 = (Integer) map.get(toolTipType);
                if (num2 == null) {
                    num2 = num;
                }
                Integer num3 = (Integer) map.get((ToolTipType) ((Pair) obj).f87263a);
                return num2.compareTo(num3 != null ? num3 : 0);
            default:
                Integer num4 = 0;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) ((Pair) obj2).f87263a;
                Map map2 = o1.f54403c;
                Integer num5 = (Integer) map2.get(toolTipTargetData.f57105a);
                if (num5 == null) {
                    num5 = num4;
                }
                Integer num6 = (Integer) map2.get(((ToolTipTargetData) ((Pair) obj).f87263a).f57105a);
                return num5.compareTo(num6 != null ? num6 : 0);
        }
    }
}
