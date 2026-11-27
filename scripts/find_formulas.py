import itertools

desiredThrow = 65.0
depowerMove = 25.0
outerDiameter = 2.4
depowerRatio = 0.5
depowerLineTail = 9.0
blockDiameter = 1.0
blockHeight = 2.5
cleatLength = 6.0
cleatWidth = 1.0
cleatHoles = 4.0
sheetingDiameter = 0.4
sheetingSpliceLoop = 4.0

bungeeLineDiameter = 0.25
bungeeLineSpliceLoop = 2.5
bungeeStretch = 1.30
bungeeRelaxedPercent = 0.60
bungeeOvershoot = 10.0
bungeeInsertShrinkage = 0.33

leaderLineDiameter = 0.3
leaderLineSpliceLoop = 2.5
leaderSplicingShrinkage = 0.20
leaderAdjustment = 30.0
chafeSleeveBury = 5.0
chafeSleeveShrink = 0.28

target_bungee_line_calculated = 242.0
target_bungee_line_measured = 171.0
target_power_leader = 230.5

leaderLineLength = 174.0
leaderLineMeasured = 169.0
bungeeLength = 32.5

variables = {
    'desiredThrow': desiredThrow,
    'depowerMove': depowerMove,
    'outerDiameter': outerDiameter,
    'depowerRatio': depowerRatio,
    'depowerLineTail': depowerLineTail,
    'blockDiameter': blockDiameter,
    'blockHeight': blockHeight,
    'cleatLength': cleatLength,
    'cleatWidth': cleatWidth,
    'cleatHoles': cleatHoles,
    'sheetingDiameter': sheetingDiameter,
    'sheetingSpliceLoop': sheetingSpliceLoop,
    'bungeeLineDiameter': bungeeLineDiameter,
    'bungeeLineSpliceLoop': bungeeLineSpliceLoop,
    'bungeeStretch': bungeeStretch,
    'bungeeRelaxedPercent': bungeeRelaxedPercent,
    'bungeeOvershoot': bungeeOvershoot,
    'bungeeInsertShrinkage': bungeeInsertShrinkage,
    'leaderLineDiameter': leaderLineDiameter,
    'leaderLineSpliceLoop': leaderLineSpliceLoop,
    'leaderSplicingShrinkage': leaderSplicingShrinkage,
    'leaderAdjustment': leaderAdjustment,
    'chafeSleeveBury': chafeSleeveBury,
    'chafeSleeveShrink': chafeSleeveShrink,
    'leaderLineLength': leaderLineLength,
    'leaderLineMeasured': leaderLineMeasured,
    'bungeeLength': bungeeLength
}

print('Searching for bungee line calculated base (162.14)...')
target_base = 162.14
for r in range(1, 5):
    for combo in itertools.combinations(variables.keys(), r):
        for signs in itertools.product([-1, 1], repeat=r):
            val = sum(s * variables[v] for s, v in zip(signs, combo))
            if abs(val - target_base) < 0.25:
                expr = ' + '.join(f'{s}*{v}' if s == 1 else f'-{v}' for s, v in zip(signs, combo))
                # clean expression
                expr = expr.replace(' + -', ' - ').replace('1*', '').replace('-1*', '-')
                print(f'Found: {expr} = {val}')

print('\nSearching for bungee line measured (171.0)...')
for r in range(1, 5):
    for combo in itertools.combinations(variables.keys(), r):
        for signs in itertools.product([-1, 1], repeat=r):
            val = sum(s * variables[v] for s, v in zip(signs, combo))
            if abs(val - target_bungee_line_measured) < 0.25:
                expr = ' + '.join(f'{s}*{v}' if s == 1 else f'-{v}' for s, v in zip(signs, combo))
                expr = expr.replace(' + -', ' - ').replace('1*', '').replace('-1*', '-')
                print(f'Found: {expr} = {val}')

print('\nSearching for power leader (230.5)...')
for r in range(1, 5):
    for combo in itertools.combinations(variables.keys(), r):
        for signs in itertools.product([-1, 1], repeat=r):
            val = sum(s * variables[v] for s, v in zip(signs, combo))
            if abs(val - target_power_leader) < 0.25:
                expr = ' + '.join(f'{s}*{v}' if s == 1 else f'-{v}' for s, v in zip(signs, combo))
                expr = expr.replace(' + -', ' - ').replace('1*', '').replace('-1*', '-')
                print(f'Found: {expr} = {val}')
