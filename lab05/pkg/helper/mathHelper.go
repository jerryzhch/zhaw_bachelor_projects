package helper

func Min(i1 int, i2 int) int {
	if i1 < i2 {
		return i1
	}
	return i2
}

func MinF(f1 float64, f2 float64) float64 {
	if f1 < f2 {
		return f1
	}
	return f2
}

func Max(i1 int, i2 int) int {
	if i1 > i2 {
		return i1
	}
	return i2
}

func MaxF(f1 float64, f2 float64) float64 {
	if f1 > f2 {
		return f1
	}
	return f2
}

func Bound(i int, lower int, upper int) int {
	return Max(Min(i, upper), lower)
}

func BoundF(f float64, lower float64, upper float64) float64 {
	return MaxF(MinF(f, upper), lower)
}
