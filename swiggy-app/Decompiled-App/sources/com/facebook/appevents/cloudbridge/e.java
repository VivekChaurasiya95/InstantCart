package com.facebook.appevents.cloudbridge;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConversionsAPISection f15953a;
    public final ConversionsAPICustomEventField b;

    public e(ConversionsAPISection conversionsAPISection, ConversionsAPICustomEventField conversionsAPICustomEventField) {
        conversionsAPICustomEventField.getClass();
        this.f15953a = conversionsAPISection;
        this.b = conversionsAPICustomEventField;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f15953a == eVar.f15953a && this.b == eVar.b;
    }

    public final int hashCode() {
        ConversionsAPISection conversionsAPISection = this.f15953a;
        return this.b.hashCode() + ((conversionsAPISection == null ? 0 : conversionsAPISection.hashCode()) * 31);
    }

    public final String toString() {
        return "SectionCustomEventFieldMapping(section=" + this.f15953a + ", field=" + this.b + ')';
    }
}
