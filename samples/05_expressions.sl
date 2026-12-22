main() {
    int n;
    n = (2 + 3) * 4 % 7;
    n = +n - -2;
    n = -(n + 1) * 3;
    if (!(n < 0) && n <= 7 || n == 12) n = n + 1;
    if (n >= 0 && n != 4 && n > -2) n = 2;
    if (!(!true || false)) n = (n + 1) * (n - 1);
    n = 24 / 3 * 2 % 5 + 8 - 3 - 1;
    n = 24 / (3 * 2) + (8 - (3 - 1));
    n = -+-(((n))) - -1;
    bool mixed = !!false || 2 + 3 * 4 >= 14 == true && 8 / 2 != 3;
    mixed = mixed == true != false;
    mixed = true || false || false && true && !false;
    mixed = "/* literal */" != "";
    func<int,int->int> a[1..2] = [lambda(int x, int y) => x + y,
                                    lambda(int x, int y) => x - y];
    int x = 5;
    int y = 3;
    n = -a[2](x, y) * (lambda(int v) => v + 1)(a[1](x, y));
}
