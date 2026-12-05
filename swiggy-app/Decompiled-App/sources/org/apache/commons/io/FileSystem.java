package org.apache.commons.io;

import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes8.dex */
public enum FileSystem {
    GENERIC(4096, false, false, Integer.MAX_VALUE, Integer.MAX_VALUE, new int[]{0}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    LINUX(8192, true, true, 255, 4096, new int[]{0, 47}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    MAC_OSX(4096, true, true, 255, 1024, new int[]{0, 47, 58}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    WINDOWS(4096, false, true, 255, 32000, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 34, 42, 47, 58, 60, 62, 63, 92, 124}, new String[]{"AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", "CON", "CONIN$", "CONOUT$", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", "NUL", "PRN"}, true, true, IOUtils.DIR_SEPARATOR_WINDOWS);

    private final int blockSize;
    private final boolean casePreserving;
    private final boolean caseSensitive;
    private final int[] illegalFileNameChars;
    private final int maxFileNameLength;
    private final int maxPathLength;
    private final char nameSeparator;
    private final char nameSeparatorOther;
    private final String[] reservedFileNames;
    private final boolean reservedFileNamesExtensions;
    private final boolean supportsDriveLetter;
    private static final boolean IS_OS_LINUX = getOsMatchesName("Linux");
    private static final boolean IS_OS_MAC = getOsMatchesName("Mac");
    private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
    private static final boolean IS_OS_WINDOWS = getOsMatchesName(OS_NAME_WINDOWS_PREFIX);
    private static final FileSystem CURRENT = current();

    FileSystem(int i2, boolean z, boolean z2, int i3, int i4, int[] iArr, String[] strArr, boolean z3, boolean z4, char c2) {
        this.blockSize = i2;
        this.maxFileNameLength = i3;
        this.maxPathLength = i4;
        Objects.requireNonNull(iArr, "illegalFileNameChars");
        this.illegalFileNameChars = iArr;
        Objects.requireNonNull(strArr, "reservedFileNames");
        this.reservedFileNames = strArr;
        this.reservedFileNamesExtensions = z3;
        this.caseSensitive = z;
        this.casePreserving = z2;
        this.supportsDriveLetter = z4;
        this.nameSeparator = c2;
        this.nameSeparatorOther = FilenameUtils.flipSeparator(c2);
    }

    private static FileSystem current() {
        if (IS_OS_LINUX) {
            return LINUX;
        }
        if (IS_OS_MAC) {
            return MAC_OSX;
        }
        return IS_OS_WINDOWS ? WINDOWS : GENERIC;
    }

    public static FileSystem getCurrent() {
        return CURRENT;
    }

    private static boolean getOsMatchesName(String str) {
        return isOsNameMatch(getSystemProperty("os.name"), str);
    }

    private static String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            System.err.println("Caught a SecurityException reading the system property '" + str + "'; the SystemUtils property value will default to null.");
            return null;
        }
    }

    private static int indexOf(CharSequence charSequence, int i2, int i3) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(i2, i3);
        }
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        if (i2 < 65536) {
            while (i3 < length) {
                if (charSequence.charAt(i3) == i2) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        if (i2 <= 1114111) {
            char[] chars = Character.toChars(i2);
            while (i3 < length - 1) {
                char cCharAt = charSequence.charAt(i3);
                int i4 = i3 + 1;
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt == chars[0] && cCharAt2 == chars[1]) {
                    return i3;
                }
                i3 = i4;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isIllegalFileNameChar(int i2) {
        return Arrays.binarySearch(this.illegalFileNameChars, i2) >= 0;
    }

    private static boolean isOsNameMatch(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toUpperCase(locale).startsWith(str2.toUpperCase(locale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$toLegalFileName$0(char c2, int i2) {
        return isIllegalFileNameChar(i2) ? c2 : i2;
    }

    private static String replace(String str, char c2, char c3) {
        if (str == null) {
            return null;
        }
        return str.replace(c2, c3);
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public char[] getIllegalFileNameChars() {
        char[] cArr = new char[this.illegalFileNameChars.length];
        int i2 = 0;
        while (true) {
            int[] iArr = this.illegalFileNameChars;
            if (i2 >= iArr.length) {
                return cArr;
            }
            cArr[i2] = (char) iArr[i2];
            i2++;
        }
    }

    public int[] getIllegalFileNameCodePoints() {
        return (int[]) this.illegalFileNameChars.clone();
    }

    public int getMaxFileNameLength() {
        return this.maxFileNameLength;
    }

    public int getMaxPathLength() {
        return this.maxPathLength;
    }

    public char getNameSeparator() {
        return this.nameSeparator;
    }

    public String[] getReservedFileNames() {
        return (String[]) this.reservedFileNames.clone();
    }

    public boolean isCasePreserving() {
        return this.casePreserving;
    }

    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    public boolean isLegalFileName(CharSequence charSequence) {
        int i2 = 0;
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() > this.maxFileNameLength || isReservedFileName(charSequence)) {
            return false;
        }
        return charSequence.chars().noneMatch(new b(this, i2));
    }

    public boolean isReservedFileName(CharSequence charSequence) {
        if (this.reservedFileNamesExtensions) {
            charSequence = trimExtension(charSequence);
        }
        return Arrays.binarySearch(this.reservedFileNames, charSequence) >= 0;
    }

    public String normalizeSeparators(String str) {
        return replace(str, this.nameSeparatorOther, this.nameSeparator);
    }

    public boolean supportsDriveLetter() {
        return this.supportsDriveLetter;
    }

    public String toLegalFileName(String str, final char c2) {
        if (isIllegalFileNameChar(c2)) {
            throw new IllegalArgumentException(String.format("The replacement character '%s' cannot be one of the %s illegal characters: %s", c2 == 0 ? "\\0" : Character.valueOf(c2), name(), Arrays.toString(this.illegalFileNameChars)));
        }
        int length = str.length();
        int i2 = this.maxFileNameLength;
        if (length > i2) {
            str = str.substring(0, i2);
        }
        int[] array = str.chars().map(new IntUnaryOperator() { // from class: org.apache.commons.io.a
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i3) {
                return this.f88916a.lambda$toLegalFileName$0(c2, i3);
            }
        }).toArray();
        return new String(array, 0, array.length);
    }

    public CharSequence trimExtension(CharSequence charSequence) {
        int iIndexOf = indexOf(charSequence, 46, 0);
        return iIndexOf < 0 ? charSequence : charSequence.subSequence(0, iIndexOf);
    }
}
