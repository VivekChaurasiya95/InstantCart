package com.facebook.appevents.cloudbridge;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConversionsAPISection f15954a;
    public final ConversionsAPIUserAndAppDataField b;

    public f(ConversionsAPISection conversionsAPISection, ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField) {
        conversionsAPISection.getClass();
        this.f15954a = conversionsAPISection;
        this.b = conversionsAPIUserAndAppDataField;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f15954a == fVar.f15954a && this.b == fVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.f15954a.hashCode() * 31;
        ConversionsAPIUserAndAppDataField conversionsAPIUserAndAppDataField = this.b;
        return iHashCode + (conversionsAPIUserAndAppDataField == null ? 0 : conversionsAPIUserAndAppDataField.hashCode());
    }

    public final String toString() {
        return "SectionFieldMapping(section=" + this.f15954a + ", field=" + this.b + ')';
    }
}
