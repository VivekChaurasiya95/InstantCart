package in.swiggy.android.compose.instamart.giftcard.customization.data;

import in.swiggy.android.compose.screen.host.GiftDimension;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static GiftDimension a(j jVar) {
        String str;
        if (jVar == null) {
            return null;
        }
        float f2 = jVar.b;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return null;
        }
        String str2 = jVar.f33212a;
        if (str2 == null) {
            str2 = "";
        }
        switch (str2.hashCode()) {
            case -1784218249:
                if (!str2.equals("ABSOLUTE")) {
                    return null;
                }
                return new GiftDimension.Absolute(f2);
            case -368039716:
                if (!str2.equals("TYPE_ABSOLUTE")) {
                    return null;
                }
                return new GiftDimension.Absolute(f2);
            case 228190924:
                if (!str2.equals("RELATIVE")) {
                    return null;
                }
                String str3 = jVar.f33213c;
                str = str3 != null ? str3 : "";
                switch (str.hashCode()) {
                    case -2103598787:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToScreenWidth(f2);
                    case -1643572611:
                        if (!str.equals("DEVICE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToScreenWidth(f2);
                    case -1503041464:
                        if (!str.equals("CONTAINER_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToContainerWidth(f2);
                    case -902209144:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToContainerWidth(f2);
                    case 82589094:
                        if (!str.equals("WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToItemWidth(f2);
                    case 476495590:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToItemWidth(f2);
                    default:
                        return null;
                }
            case 1644369457:
                if (!str2.equals("TYPE_RELATIVE")) {
                    return null;
                }
                String str4 = jVar.f33213c;
                if (str4 != null) {
                }
                switch (str.hashCode()) {
                    case -2103598787:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToScreenWidth(f2);
                    case -1643572611:
                        if (!str.equals("DEVICE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToScreenWidth(f2);
                    case -1503041464:
                        if (!str.equals("CONTAINER_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToContainerWidth(f2);
                    case -902209144:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToContainerWidth(f2);
                    case 82589094:
                        if (!str.equals("WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToItemWidth(f2);
                    case 476495590:
                        if (!str.equals("RELATIVE_DIMENSION_REFERENCE_WIDTH")) {
                            return null;
                        }
                        return new GiftDimension.RelativeToItemWidth(f2);
                    default:
                        return null;
                }
            default:
                return null;
        }
    }
}
