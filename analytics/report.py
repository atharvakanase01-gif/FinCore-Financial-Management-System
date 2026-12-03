import json
from decimal import Decimal
from collections import defaultdict
from urllib.request import urlopen
from urllib.error import URLError

def summarize(transactions):
    income = expenses = Decimal('0')
    categories = defaultdict(Decimal)
    flagged = []
    for item in transactions:
        amount = Decimal(str(item['amount']))
        if item['type'] == 'income':
            income += amount
        else:
            expenses += amount
            categories[item['category']] += amount
            if amount >= 50000:
                flagged.append(item['title'])
    return income, expenses, categories, flagged

def main():
    try:
        with urlopen('http://127.0.0.1:8080/api/transactions', timeout=10) as response:
            rows = json.load(response, parse_float=Decimal)
    except URLError as exc:
        print('Start the Java backend first:', exc)
        return 1
    income, expenses, categories, flagged = summarize(rows)
    print(f'FINCORE REPORT\nIncome: INR {income:,.2f}\nExpenses: INR {expenses:,.2f}\nBalance: INR {income-expenses:,.2f}')
    for category, amount in sorted(categories.items(), key=lambda item: item[1], reverse=True):
        print(f'{category}: INR {amount:,.2f} ({amount/expenses*100:.1f}%)')
    print('Large expense alerts (rule-based):', ', '.join(flagged) or 'None')
    return 0

if __name__ == '__main__':
    raise SystemExit(main())
