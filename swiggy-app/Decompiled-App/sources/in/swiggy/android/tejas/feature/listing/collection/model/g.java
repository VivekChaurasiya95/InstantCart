package in.swiggy.android.tejas.feature.listing.collection.model;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final String backgroundColor;
    private final String buttonColor;

    @NotNull
    private final String buttonText;
    private final String buttonTextColor;
    private final CalendarData calendarData;

    @NotNull
    private final String calloutText;
    private final CTA cta;
    private final Object mediaCard;

    public g(String str, String str2, String str3, String str4, String str5, CTA cta, CalendarData calendarData, Object obj) {
        str.getClass();
        str2.getClass();
        this.calloutText = str;
        this.buttonText = str2;
        this.buttonColor = str3;
        this.buttonTextColor = str4;
        this.backgroundColor = str5;
        this.cta = cta;
        this.calendarData = calendarData;
        this.mediaCard = obj;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final String b() {
        return this.buttonColor;
    }

    public final String c() {
        return this.buttonText;
    }

    public final String d() {
        return this.buttonTextColor;
    }

    public final CalendarData e() {
        return this.calendarData;
    }

    public final String f() {
        return this.calloutText;
    }

    public final CTA g() {
        return this.cta;
    }

    public final Object h() {
        return this.mediaCard;
    }
}
